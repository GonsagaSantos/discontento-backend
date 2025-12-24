package com.fatec.miguel.discontento.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class HealthCheck {

    Map<String, String> mensagem = new HashMap<>();

    @GetMapping("/")
    public Map<String, String> healthCheck() { 
        mensagem.put("message", "The app is running!");
        return mensagem;
    }
}
