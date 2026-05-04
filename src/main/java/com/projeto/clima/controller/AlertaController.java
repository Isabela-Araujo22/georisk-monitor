package com.projeto.clima.controller;

import com.projeto.clima.entity.Alerta;
import com.projeto.clima.entity.Usuario;
import com.projeto.clima.repository.AlertaRepository;
import com.projeto.clima.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/alertas")
@CrossOrigin("*")
public class AlertaController {

    @Autowired private AlertaRepository alertaRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    // GET /alertas — público, lista todos
    @GetMapping
    public List<Alerta> listar() {
        return alertaRepository.findAll();
    }

    // GET /alertas/meus — só os do usuário logado
    @GetMapping("/meus")
    public ResponseEntity<?> meus(Authentication auth) {
        Long id = (Long) auth.getCredentials();
        return ResponseEntity.ok(alertaRepository.findByUsuarioId(id));
    }

    // POST /alertas — salva alerta (exige token)
    @PostMapping
    public ResponseEntity<?> salvar(
        @RequestBody Alerta alerta,
        Authentication auth
    ) {
        if (auth != null) {
            Long id = (Long) auth.getCredentials();
            usuarioRepository.findById(id).ifPresent(alerta::setUsuario);
        }
        return ResponseEntity.ok(alertaRepository.save(alerta));
    }

    // DELETE /alertas/{id} — só o dono pode deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(
        @PathVariable Long id,
        Authentication auth
    ) {
        Long usuarioId = (Long) auth.getCredentials();
        return alertaRepository.findById(id).map(alerta -> {
            if (alerta.getUsuario() == null ||
                !alerta.getUsuario().getId().equals(usuarioId)) {
                return ResponseEntity.status(403)
                    .body(Map.of("erro", "Sem permissão."));
            }
            alertaRepository.delete(alerta);
            return ResponseEntity.ok(Map.of("mensagem", "Alerta removido."));
        }).orElse(ResponseEntity.notFound().build());
    }
}
