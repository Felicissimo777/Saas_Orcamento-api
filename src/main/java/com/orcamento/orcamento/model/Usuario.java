package com.orcamento.orcamento.model;

import org.hibernate.annotations.UuidGenerator;
import jakarta.persistence.*;
import java.util.UUID;
import jakarta.persistence.Column;

@Entity
public class Usuario {
    @Id
    @UuidGenerator
    @Column(columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    private String email;
    private String senha;

    public Usuario() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
