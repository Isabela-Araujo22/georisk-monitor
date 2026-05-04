package com.projeto.clima.controller;

import com.projeto.clima.entity.Usuario;
import com.projeto.clima.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    // GET /usuarios/perfil — retorna dados do usuário logado
    @GetMapping("/perfil")
    public ResponseEntity<?> perfil(Authentication auth) {
        Long id = (Long) auth.getCredentials();
        return repository.findById(id)
            .map(u -> ResponseEntity.ok(Map.of(
                "id",       u.getId(),
                "nome",     u.getNome(),
                "email",    u.getEmail(),
                "telefone", u.getTelefone() != null ? u.getTelefone() : ""
            )))
            .orElse(ResponseEntity.notFound().build());
    }
}
