package com.fatec.miguel.discontento.dtos;

import java.util.List;
import java.util.stream.Collectors;

import com.fatec.miguel.discontento.entities.Pedido;

public class PedidoDTO {

    private Long idPedido;
    private Long idCliente;
    private String nomeCliente;
    private List<ItemPedidoDTO> itens;
    private String status;
    private float valorTotal;
    private String dataPedido;
    private String hashPedido = null;
    private String cepEntrega;
    private String logradouroEntrega;
    private String numeroEntrega;
    private String bairroEntrega;
    private String cidadeEntrega;
    private String telefoneContato;

    public PedidoDTO() {
    }

    public PedidoDTO(Pedido pedido) {
        this.idPedido = pedido.getIdPedido();
        this.status = pedido.getStatus();
        this.valorTotal = pedido.getValorTotal();
        this.dataPedido = pedido.getDataPedido();

        if(pedido.getHashPedido() == null) {
            this.hashPedido = null;
        } else {
            this.hashPedido = pedido.getHashPedido();
        }

        if (pedido.getCliente() != null) {
            this.idCliente = pedido.getCliente().getIdCliente();
            this.nomeCliente = pedido.getCliente().getNome();
        }

        if (pedido.getItens() != null) {
            this.itens = pedido.getItens().stream()
                               .map(ItemPedidoDTO::new)
                               .collect(Collectors.toList());
        }

        this.cepEntrega = pedido.getCepEntrega();
        this.logradouroEntrega = pedido.getLogradouroEntrega();
        this.numeroEntrega = pedido.getNumeroEntrega();
        this.bairroEntrega = pedido.getBairroEntrega();
        this.cidadeEntrega = pedido.getCidadeEntrega();
        this.telefoneContato = pedido.getTelefoneContatoEntrega();
    }

    // Getters e Setters
    public Long getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public List<ItemPedidoDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoDTO> itens) {
        this.itens = itens;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(String dataPedido) {
        this.dataPedido = dataPedido;
    }

    public String getHashPedido() {
        return hashPedido;
    }

    public void setHashPedido(String hashPedido) {
        this.hashPedido = hashPedido;
    }

    public String getCepEntrega() {
        return cepEntrega;
    }

    public void setCepEntrega(String cepEntrega) {
        this.cepEntrega = cepEntrega;
    }

    public String getLogradouroEntrega() {
        return logradouroEntrega;
    }

    public void setLogradouroEntrega(String logradouroEntrega) {
        this.logradouroEntrega = logradouroEntrega;
    }

    public String getNumeroEntrega() {
        return numeroEntrega;
    }

    public void setNumeroEntrega(String numeroEntrega) {
        this.numeroEntrega = numeroEntrega;
    }

    public String getBairroEntrega() {
        return bairroEntrega;
    }

    public void setBairroEntrega(String bairroEntrega) {
        this.bairroEntrega = bairroEntrega;
    }

    public String getCidadeEntrega() {
        return cidadeEntrega;
    }

    public void setCidadeEntrega(String cidadeEntrega) {
        this.cidadeEntrega = cidadeEntrega;
    }

    public String getTelefoneContato() {
        return telefoneContato;
    }

    public void setTelefoneContato(String telefoneContato) {
        this.telefoneContato = telefoneContato;
    }

    
}