package com.fiap.ec.backend_codexis.controller;

import com.fiap.ec.backend_codexis.model.Alerta;
import com.fiap.ec.backend_codexis.service.AlertaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alertas")
@CrossOrigin
public class AlertaController {

    private final AlertaService alertaService;

    public AlertaController(AlertaService alertaService) {
        this.alertaService = alertaService;
    }

    @PostMapping
    public ResponseEntity<Alerta> criar(@RequestBody Alerta alerta) {
        Alerta alertaSalvo = alertaService.salvar(alerta);
        return ResponseEntity.status(HttpStatus.CREATED).body(alertaSalvo);
    }

    @GetMapping
    public ResponseEntity<List<Alerta>> listar() {
        List<Alerta> alertas = alertaService.listar();
        return ResponseEntity.ok(alertas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alerta> buscarPorId(@PathVariable Long id) {
        Alerta alerta = alertaService.buscarPorId(id);
        return ResponseEntity.ok(alerta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alerta> atualizar(@PathVariable Long id, @RequestBody Alerta alerta) {
        Alerta alertaAtualizado = alertaService.atualizar(id, alerta);
        return ResponseEntity.ok(alertaAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        alertaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
