package com.projeto.clima.controller;

import com.projeto.clima.entity.Usuario;
import com.projeto.clima.repository.UsuarioRepository;
import com.projeto.clima.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired private UsuarioRepository repository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    // POST /api/auth/cadastrar
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody Usuario usuario) {
        if (repository.findByEmail(usuario.getEmail()).isPresent()) {
            return ResponseEntity.badRequest()
                .body(Map.of("erro", "E-mail já cadastrado."));
        }
        if (usuario.getSenha() == null || usuario.getSenha().length() < 6) {
            return ResponseEntity.badRequest()
                .body(Map.of("erro", "Senha deve ter ao menos 6 caracteres."));
        }

        // Criptografa a senha antes de salvar
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        Usuario salvo = repository.save(usuario);

        String token = jwtUtil.gerarToken(salvo.getEmail(), salvo.getId());
        return ResponseEntity.ok(Map.of(
            "token", token,
            "id",    salvo.getId(),
            "nome",  salvo.getNome(),
            "email", salvo.getEmail()
        ));
    }

    // POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String senha = body.get("senha");

        Optional<Usuario> opt = repository.findByEmail(email);
        if (opt.isEmpty()) {
            return ResponseEntity.status(401)
                .body(Map.of("erro", "E-mail não encontrado."));
        }

        Usuario usuario = opt.get();
        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            return ResponseEntity.status(401)
                .body(Map.of("erro", "Senha incorreta."));
        }

        String token = jwtUtil.gerarToken(usuario.getEmail(), usuario.getId());
        return ResponseEntity.ok(Map.of(
            "token", token,
            "id",    usuario.getId(),
            "nome",  usuario.getNome(),
            "email", usuario.getEmail()
        ));
    }
}
