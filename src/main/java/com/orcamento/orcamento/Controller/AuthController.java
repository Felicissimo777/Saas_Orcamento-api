package com.orcamento.orcamento.Controller;

import com.orcamento.orcamento.dto.LoginDTO;
import com.orcamento.orcamento.model.Usuario;
import com.orcamento.orcamento.repository.UsuarioRepository;
import com.orcamento.orcamento.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO body) {
        Usuario usuario = usuarioRepository.findByEmail(body.getEmail()).orElse(null);
        if (usuario == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Credenciais inválidas"));
        }

        if (!passwordEncoder.matches(body.getSenha(), usuario.getSenha())) {
            return ResponseEntity.status(401).body(Map.of("error", "Credenciais inválidas"));
        }

        String token = jwtUtil.generateToken(usuario.getEmail());
        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginDTO body) {
        if (usuarioRepository.findByEmail(body.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email já cadastrado"));
        }

        Usuario novo = new Usuario();
        novo.setEmail(body.getEmail());
        String encoded = passwordEncoder.encode(body.getSenha());
        novo.setSenha(encoded);
        usuarioRepository.save(novo);

        return ResponseEntity.ok(Map.of("message", "Usuário criado"));
    }
}
