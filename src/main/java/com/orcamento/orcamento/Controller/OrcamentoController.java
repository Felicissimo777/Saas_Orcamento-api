package com.orcamento.orcamento.Controller;

import java.util.UUID;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.orcamento.orcamento.repository.OrcamentoRepository;
import com.orcamento.orcamento.model.Orcamento;

@RestController
public class OrcamentoController {

  @Autowired
  private OrcamentoRepository repository;

  @PostMapping("/orcamento")
  public Orcamento criarOrcamento(@RequestBody Orcamento orcamento) {
    return repository.save(orcamento);
  }

  @GetMapping("/orcamento/{id}")
  public ResponseEntity<Orcamento> buscaPorId(@PathVariable UUID id) {
    return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/o/{id}")
  public ResponseEntity<Orcamento> visualizarOrcamento(@PathVariable UUID id) {
    return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @PatchMapping("/o/{id}/visualizado")
  public ResponseEntity<Orcamento> marcarComoVisualizado(@PathVariable UUID id) {
    return repository.findById(id).map(orcamento -> {
      orcamento.setVisualizado(true);
      repository.save(orcamento);
      return ResponseEntity.ok(orcamento);
    }).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/orcamento")
  public List<Orcamento> listarTodos() {
    return repository.findAll();
  }

  @PutMapping("/orcamento/{id}")
  public ResponseEntity<Orcamento> atualizarOrcamento(@PathVariable UUID id, @RequestBody Orcamento dadosAtualizados) {
    return repository.findById(id).map(orcamento -> {
      orcamento.setCliente(dadosAtualizados.getCliente());
      orcamento.setServico(dadosAtualizados.getServico());
      orcamento.setValor(dadosAtualizados.getValor());
      orcamento.setPrazo(dadosAtualizados.getPrazo());
      Orcamento orcamentoAtualizado = repository.save(orcamento);
      return ResponseEntity.ok(orcamentoAtualizado);
    }).orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/orcamento/{id}")
  public ResponseEntity<Void> deletarOrcamento(@PathVariable UUID id) {
    if (!repository.existsById(id)) {
      return ResponseEntity.notFound().build();
    }
    repository.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
