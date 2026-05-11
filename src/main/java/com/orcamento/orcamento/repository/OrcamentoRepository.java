package com.orcamento.orcamento.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.orcamento.orcamento.model.Orcamento;

import java.util.UUID;

public interface OrcamentoRepository extends JpaRepository<Orcamento, UUID> {
}
