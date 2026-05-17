package com.fiap.ec.backend_codexis.service;

import com.fiap.ec.backend_codexis.model.Camera;
import com.fiap.ec.backend_codexis.repository.CameraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CameraService {

    private final CameraRepository cameraRepository;

    public CameraService(CameraRepository cameraRepository) {
        this.cameraRepository = cameraRepository;
    }

    public Camera salvar(Camera camera) {
        return cameraRepository.save(camera);
    }

    public List<Camera> listar() {
        return cameraRepository.findAll();
    }

    public Camera buscarPorId(Long id) {
        return cameraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Camera nao encontrada"));
    }

    public Camera atualizar(Long id, Camera cameraAtualizada) {
        Camera cameraExistente = buscarPorId(id);
        cameraExistente.setNome(cameraAtualizada.getNome());
        cameraExistente.setLocalizacao(cameraAtualizada.getLocalizacao());
        cameraExistente.setAtiva(cameraAtualizada.getAtiva());
        return cameraRepository.save(cameraExistente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        cameraRepository.deleteById(id);
    }

}
