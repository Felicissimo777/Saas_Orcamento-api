package com.orcamento.orcamento.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.orcamento.orcamento.model.Usuario;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {
    Optional<Usuario> findByEmail(String email);

}
