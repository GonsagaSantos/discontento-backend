package com.fatec.miguel.discontento.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.miguel.discontento.dtos.ItemPedidoDTO;
import com.fatec.miguel.discontento.dtos.PedidoDTO;
import com.fatec.miguel.discontento.entities.Cliente;
import com.fatec.miguel.discontento.entities.ItemPedido;
import com.fatec.miguel.discontento.entities.Pedido;
import com.fatec.miguel.discontento.entities.Produto;
import com.fatec.miguel.discontento.repositories.ClienteRepository;
import com.fatec.miguel.discontento.repositories.ItemPedidoRepository;
import com.fatec.miguel.discontento.repositories.PedidoRepository;
import com.fatec.miguel.discontento.repositories.ProdutoRepository;
import com.fatec.miguel.discontento.services.LojaService;

@RestController
@CrossOrigin(origins = "*")
public class PedidoController {

    @Autowired
    LojaService util;

    @Autowired
    PedidoRepository bd;

    @Autowired
    ProdutoRepository bdProduto;

    @Autowired
    ClienteRepository bdCliente;

    @Autowired
    ItemPedidoRepository bdItemPedido;

    Map<String, String> mensagem = new HashMap<>();
    
    @PostMapping("/api/pedido/")
    public Map<String, String> gravar(@RequestBody Pedido pedido){
        ArrayList<String> detalhes = new ArrayList<>(); 

        float valorTotal = 0;

        try {    
            Cliente cliente = bdCliente.findById(pedido.getCliente().getIdCliente()).orElse(null);
            if(cliente == null) {
                mensagem.put("mensagem", "Erro ao gravar pedido. Cliente não cadastrado.");
                return mensagem;
            }

            if(pedido.getCepEntrega() == null || pedido.getCepEntrega().trim().isEmpty()) { pedido.setCepEntrega(cliente.getCep()); }

            if(pedido.getLogradouroEntrega() == null || pedido.getLogradouroEntrega().trim().isEmpty()) { pedido.setLogradouroEntrega(cliente.getLogradouro()); }

            if(pedido.getTelefoneContatoEntrega() == null || pedido.getTelefoneContatoEntrega().trim().isEmpty()) { pedido.setTelefoneContatoEntrega(cliente.getNumeroContato()); }

            pedido.setCliente(cliente);
            pedido.setHashPedido(util.md5(String.valueOf(UUID.randomUUID())));
            
            for(ItemPedido item : pedido.getItens()) {
    
                if (item.getProduto() == null || !bdProduto.existsById(item.getProduto().getIdProduto())) {
                    mensagem.put("mensagem", "Erro ao gravar pedido. O disco não está no catálogo.");
                    return mensagem;
                }
                
                Produto produto = bdProduto.findById(item.getProduto().getIdProduto()).orElse(null); 
                
                detalhes.add(item.getQuantidade() + " x " + produto.getNome() + " - R$ " + produto.getValor() + "<br>");
                pedido.setValorTotal(valorTotal += produto.getValor() * item.getQuantidade());
                produto.decrementarQuantidade(item.getQuantidade());
                item.setPedido(pedido);
                item.setIdItem(null);
            }
            
            bd.save(pedido);

            String detalhesTexto = String.join("", detalhes);
            String email =  "<b>Email de confirmação de pedido</b><br><br>" +
                            "Olá, "+ cliente.getNome() + "!<br>Obrigado por comprar na Discontento! "+
                            "Aqui estão os detalhes do pedido:<br> " +
                            detalhesTexto +
                            "<br><br>" +
                            "<b>Clique abaixo para confirmar a compra.<b><br>" +
                            "<a href='http://localhost:4200/api/pedido/confirmar/"+ pedido.getHashPedido() +"'>Confirmar Pedido</a>";
            util.enviaEmailHTML(cliente.getEmail(), "Confirmação de pedido", email);
    
            mensagem.put("mensagem", "Pedido gravado com sucesso! A confirmação do pedido foi enviada no seu email.");
            return mensagem;

        } catch (NullPointerException e) {
            System.out.println("Erro ao gravar novo pedido.");
            mensagem.put("mensagem", "Erro ao gravar novo pedido." + e);
            return mensagem;
        }
    }

    @GetMapping("/api/pedido/confirmar/{hash}")
    public Map<String, String> confirmarPedido(@PathVariable("hash") String hash) {
        try {
            Pedido pedido = bd.findByHashPedido(hash);
            pedido.setStatus("confirmado");
            bd.save(pedido);

            mensagem.put("mensagem", "Pedido confirmado!");
            
            util.enviarEmail(pedido.getCliente().getEmail(), "Pedido confirmado.", "Pedido confirmado com sucesso!");

            return mensagem;
        } catch (Exception e) {
            mensagem.put("erro", "Erro ao confirmar pedido." + e);
            return mensagem;
        }
    }

    @GetMapping("/api/pedido/user/{idCliente}")
    public List<PedidoDTO> buscarPedidosPorCliente(@PathVariable("idCliente") Long idCliente) {
        List<Pedido> pedidos = bd.findByCliente_IdCliente(idCliente);
        return pedidos.stream().map(PedidoDTO::new).collect(Collectors.toList());
    }

    @GetMapping("/api/pedido/{id}")
    public PedidoDTO buscarPedidoPorId(@PathVariable("id") Long id) {
        Optional<Pedido> pedido = bd.findById(id);
        
        if(!pedido.isPresent()) {
            return new PedidoDTO();
        }
        
        List<ItemPedidoDTO> itensDTO = pedido.get().getItens().stream()
            .map(ItemPedidoDTO::new)
            .collect(Collectors.toList());

        PedidoDTO retorno = new PedidoDTO();
        retorno.setIdPedido(id);
        retorno.setStatus(pedido.get().getStatus());
        retorno.setValorTotal(pedido.get().getValorTotal());
        retorno.setDataPedido(pedido.get().getDataPedido());
        retorno.setIdCliente(pedido.get().getCliente().getIdCliente());
        retorno.setNomeCliente(pedido.get().getCliente().getNome());
        retorno.setItens(itensDTO);
        return retorno;
    }

    @GetMapping("/api/pedido/")
    public List<PedidoDTO> buscarTodos() {
        List<Pedido> pedidos = bd.findAll();
        return pedidos.stream().map(PedidoDTO::new).collect(Collectors.toList());
    }

    @PutMapping("/api/pedido/")
    public Map<String, String> alterarPedido(@RequestBody Pedido pedido) {
        try {
            Optional<Pedido> pedidoAlterado = bd.findById(pedido.getIdPedido());
            if (pedidoAlterado.isPresent()) {
                pedido.setCliente(pedidoAlterado.get().getCliente());
                pedido.setHashPedido(pedidoAlterado.get().getHashPedido());
                pedido.setItens(pedidoAlterado.get().getItens());
                bd.save(pedido);
            }
            mensagem.put("message", "O pedido foi alterado com sucesso!");
            return mensagem;
        } catch (Exception e) {
            mensagem.put("message", "Erro ao alterar o pedido. " + e);
            return mensagem;
        }
    }

    @DeleteMapping("/api/pedido/{idPedido}/item/{idItem}")
    public Map<String, String> deletarItemPedido(@PathVariable("idPedido") long idPedido, @PathVariable("idItem") long idItem) {
        try {
            bdItemPedido.deleteById(idItem);
            mensagem.put("message", "Item "+idItem+" removido do pedido "+idPedido+"!");
            return mensagem;
        } catch (Exception e) {
            mensagem.put("erro", "Erro ao deletar item. " + e);
            return mensagem;
        }
    }

    @DeleteMapping("/api/pedido/{id}")
    public Map<String, String> deletarPedido(@PathVariable("id") Long id) {
        bd.deleteById(id);
        mensagem.put("message", "O pedido "+id+" foi deletado com sucesso!"); 
        return mensagem;
    }
}
