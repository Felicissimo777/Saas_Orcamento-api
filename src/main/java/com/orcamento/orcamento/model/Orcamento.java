package com.orcamento.orcamento.model;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

@Entity
public class Orcamento {

    @Id
    @UuidGenerator
    @Column(columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;
    private String cliente;
    private String servico;
    private double valor;
    private String prazo;
    private boolean visualizado;

    public Orcamento() {
        this.visualizado = false;
    }

    public UUID getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getServico() {
        return servico;
    }

    public void setServico(String servico) {
        this.servico = servico;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getPrazo() {
        return prazo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    public boolean isVisualizado() {
        return visualizado;
    }

    public void setVisualizado(boolean visualizado) {
        this.visualizado = visualizado;
    }
}

/*Fiz os campos importantes do SaaS com o ID servindo para o link do orçamento ser único, utilizando conceitos de estrutura de dados na Classe Orcamento */