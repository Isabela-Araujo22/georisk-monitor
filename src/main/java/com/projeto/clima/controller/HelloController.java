package com.projeto.clima.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "API funcionando 🚀";
    }

    // 👇 ADICIONA AQUI
    @GetMapping("/teste")
    public String teste() {
        return "teste funcionando";
    }
}