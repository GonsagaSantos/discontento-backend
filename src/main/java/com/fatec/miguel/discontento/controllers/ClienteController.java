package com.fatec.miguel.discontento.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.miguel.discontento.dtos.EmailDTO;
import com.fatec.miguel.discontento.entities.Cliente;
import com.fatec.miguel.discontento.entities.PasswordResetToken;
import com.fatec.miguel.discontento.repositories.ClienteRepository;
import com.fatec.miguel.discontento.repositories.PasswordResetTokenRepository;
import com.fatec.miguel.discontento.services.LojaService;
import com.fatec.miguel.discontento.services.TokenService;

@RestController
@CrossOrigin(origins = "*")
public class ClienteController {

    @Autowired
    private ClienteRepository bd;

    @Autowired
    private LojaService util;

    @Autowired
    private TokenService tokenService; 

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    Map<String, String> mensagem = new HashMap<>();

    @PostMapping("/api/cliente")
    public Map<String, String> gravar(@RequestBody Cliente obj) {
        try {
            List<Cliente> clienteDuplicado = bd.findAllByEmail(obj.getEmail()); 

            if(!clienteDuplicado.isEmpty()) {
                mensagem.put("message", "O e-mail já está cadastrado no sistema! Fazer login?"); 
                return mensagem;
            }

            obj.setSenha(util.md5(obj.getSenha()));
            obj.setAtivo(0);
            bd.save(obj);

            String email = "<b>Email de confirmação de cadastro</b><br><br>" +
                    "Seja bem vindo, " + obj.getNome() + "!<br><br>" +
                    "Clique no link abaixo para confirmar o seu cadastro:<br><br>" +
                    "<a href='http://localhost:8080/api/cliente/efetivar/" + obj.getIdCliente() + "'>Clique aqui</a>";
            
            try {
                util.enviaEmailHTML(obj.getEmail(), "Confirmação de novo cadastro", email);
            } catch (Exception e) {
                mensagem.put("message", "Erro ao enviar e-mail de confirmação.");
                return mensagem;
            }

            mensagem.put("message", "Cliente gravado com sucesso! Verifique seu e-mail para confirmar o cadastro.");
            return mensagem;
        } catch (Exception e) {
            mensagem.put("message", "Erro ao gravar novo cliente.\n" + e.getMessage());
            return mensagem;
        }
    }

    @GetMapping("/api/cliente")
    public List<Cliente> listarTodos() {
        return bd.findAll();
    }

    @PatchMapping("/api/cliente/efetivar/{id}")
    public Map<String, String> efetivarCadastro(@PathVariable("id") Long id) {
        Optional<Cliente> opt = bd.findById(id);
        if (opt.isPresent()) {
            Cliente obj = opt.get();
            obj.setAtivo(1);
            bd.save(obj);
            mensagem.put("message", "Cadastro confirmado com sucesso!");
            return mensagem;
        } else {
            mensagem.put("message", "Cliente não encontrado!");
            return mensagem;
        }
    }

    @PostMapping("/api/cliente/login")
    public Object fazerLogin(@RequestBody Cliente obj) {
        String senhaMd5 = util.md5(obj.getSenha());
        Optional<Cliente> retorno = bd.fazerLogin(obj.getEmail(), senhaMd5);
        if (retorno.isPresent()) {
            return retorno.get();
        } else {
            mensagem.put("message", "Senha ou e-mail inválidos.");
            return mensagem;
        }
    }

    @PostMapping("/api/cliente/redefinir-senha/")
    public Map<String, String> solicitarReset(@RequestBody EmailDTO emailDto) {
        
        Optional<Cliente> opt = bd.findByEmail(emailDto.getEmail());
        
        if (opt.isEmpty()) {
            return Map.of("message", "Se o e-mail estiver cadastrado, você receberá um link de redefinição.");
        }
        
        Cliente cliente = opt.get();
        PasswordResetToken token = tokenService.createPasswordResetToken(cliente);
        
        String resetUrl = "http://localhost:4200/usuario/nova-senha/" + token.getToken();
        String emailContent = "Clique no link para redefinir sua senha (válido por 30 minutos): <a href='" + resetUrl + "'>Redefinir Senha</a>";
        
        util.enviaEmailHTML(cliente.getEmail(), "Redefinição de Senha", emailContent);

        return Map.of("message", "Link de redefinição enviado com sucesso.");
    }

    @PostMapping("/api/cliente/redefinir-senha/{token}")
    public Map<String, String> definirNovaSenhaSegura(@PathVariable String token, @RequestBody String novaSenha) {
        
        Optional<PasswordResetToken> tokenOpt = tokenRepository.findByToken(token);
        
        if (tokenOpt.isEmpty() || tokenOpt.get().isExpired()) {
            return Map.of("message", "Token inválido ou expirado. Solicite uma nova redefinição.");
        }
        
        PasswordResetToken resetToken = tokenOpt.get();
        Cliente cliente = resetToken.getCliente();
        
        cliente.setSenha(util.md5(novaSenha)); 
        bd.save(cliente); 
        
        tokenRepository.delete(resetToken); 
        
        return Map.of("message", "Senha alterada com sucesso! Você pode fazer login.");
    }

    @GetMapping("/api/cliente/{id}")
    public Cliente carregar(@PathVariable("id") Long id) {
        return bd.findById(id).orElse(new Cliente());
    }

    @DeleteMapping("/api/cliente/{id}")
    public void deletar(@PathVariable("id") Long id) {
        bd.deleteById(id);
    }

    @GetMapping("/api/cliente/ativos")
    public List<Cliente> listarAtivos() {
        return bd.listaAtivos();
    }

    @GetMapping("/api/cliente/inativos")
    public List<Cliente> listarInativos() {
        return bd.listaInativos();
    }
}
