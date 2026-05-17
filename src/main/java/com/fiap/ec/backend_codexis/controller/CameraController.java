package com.fiap.ec.backend_codexis.controller;

import com.fiap.ec.backend_codexis.model.Camera;
import com.fiap.ec.backend_codexis.service.CameraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cameras")
@CrossOrigin
public class CameraController {

    private final CameraService cameraService;

    public CameraController(CameraService cameraService) {
        this.cameraService = cameraService;
    }

    @PostMapping
    public ResponseEntity<Camera> criar(@RequestBody Camera camera) {
        Camera cameraSalva = cameraService.salvar(camera);
        return ResponseEntity.status(HttpStatus.CREATED).body(cameraSalva);
    }

    @GetMapping
    public ResponseEntity<List<Camera>> listar() {
        List<Camera> cameras = cameraService.listar();
        return ResponseEntity.ok(cameras);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Camera> buscarPorId(@PathVariable Long id) {
        Camera camera = cameraService.buscarPorId(id);
        return ResponseEntity.ok(camera);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Camera> atualizar(@PathVariable Long id, @RequestBody Camera camera) {
        Camera cameraAtualizada = cameraService.atualizar(id, camera);
        return ResponseEntity.ok(cameraAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        cameraService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}