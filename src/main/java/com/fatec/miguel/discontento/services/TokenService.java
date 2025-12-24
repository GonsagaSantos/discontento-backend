package com.fatec.miguel.discontento.services;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.miguel.discontento.entities.Cliente;
import com.fatec.miguel.discontento.entities.PasswordResetToken;
import com.fatec.miguel.discontento.repositories.PasswordResetTokenRepository;

@Service
public class TokenService {

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    public PasswordResetToken createPasswordResetToken(Cliente cliente) {
        
        String token = UUID.randomUUID().toString();
        
        LocalDateTime expiryDate = LocalDateTime.now().plusMinutes(30);
        
        PasswordResetToken myToken = new PasswordResetToken();
        myToken.setToken(token);
        myToken.setCliente(cliente);
        myToken.setExpiryDate(expiryDate);
        
        tokenRepository.save(myToken);
        
        return myToken;
    }
}