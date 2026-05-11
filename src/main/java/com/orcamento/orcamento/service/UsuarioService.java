
package com.orcamento.orcamento.service;

import com.orcamento.orcamento.model.Usuario;
import com.orcamento.orcamento.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
  @Autowired
  private UsuarioRepository usuarioRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  public Usuario save(Usuario usuario) {
    // Criptografa a senha antes de salvar
    String encoded = passwordEncoder.encode(usuario.getSenha());
    usuario.setSenha(encoded);
    return usuarioRepository.save(usuario);
  }
}
