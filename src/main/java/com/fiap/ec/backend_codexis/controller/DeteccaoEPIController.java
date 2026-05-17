package com.fiap.ec.backend_codexis.controller;

import com.fiap.ec.backend_codexis.model.DeteccaoEPI;
import com.fiap.ec.backend_codexis.service.DeteccaoEPIService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deteccoes")
@CrossOrigin
public class DeteccaoEPIController {

    private final DeteccaoEPIService deteccaoEPIService;

    public DeteccaoEPIController(DeteccaoEPIService deteccaoEPIService) {
        this.deteccaoEPIService = deteccaoEPIService;
    }

    @PostMapping
    public ResponseEntity<DeteccaoEPI> criar(@RequestBody DeteccaoEPI deteccaoEPI) {
        DeteccaoEPI deteccaoSalva = deteccaoEPIService.salvar(deteccaoEPI);
        return ResponseEntity.status(HttpStatus.CREATED).body(deteccaoSalva);
    }

    @GetMapping
    public ResponseEntity<List<DeteccaoEPI>> listar() {
        List<DeteccaoEPI> deteccoes = deteccaoEPIService.listar();
        return ResponseEntity.ok(deteccoes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeteccaoEPI> buscarPorId(@PathVariable Long id) {
        DeteccaoEPI deteccao = deteccaoEPIService.buscarPorId(id);
        return ResponseEntity.ok(deteccao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeteccaoEPI> atualizar(@PathVariable Long id, @RequestBody DeteccaoEPI deteccaoEPI) {
        DeteccaoEPI deteccaoAtualizada = deteccaoEPIService.atualizar(id, deteccaoEPI);
        return ResponseEntity.ok(deteccaoAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        deteccaoEPIService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
