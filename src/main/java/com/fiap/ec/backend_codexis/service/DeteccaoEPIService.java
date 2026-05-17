package com.fiap.ec.backend_codexis.service;

import com.fiap.ec.backend_codexis.model.DeteccaoEPI;
import com.fiap.ec.backend_codexis.repository.DeteccaoEPIRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeteccaoEPIService {

    private final DeteccaoEPIRepository deteccaoEPIRepository;

    public DeteccaoEPIService(DeteccaoEPIRepository deteccaoEPIRepository) {
        this.deteccaoEPIRepository = deteccaoEPIRepository;
    }

    public DeteccaoEPI salvar(DeteccaoEPI deteccaoEPI) {
        return deteccaoEPIRepository.save(deteccaoEPI);
    }

    public List<DeteccaoEPI> listar() {
        return deteccaoEPIRepository.findAll();
    }

    public DeteccaoEPI buscarPorId(Long id) {
        return deteccaoEPIRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeteccaoEPI nao encontrada"));
    }

    public DeteccaoEPI atualizar(Long id, DeteccaoEPI deteccaoAtualizada) {
        DeteccaoEPI deteccaoExistente = buscarPorId(id);
        deteccaoExistente.setCamera(deteccaoAtualizada.getCamera());
        deteccaoExistente.setTipoEPI(deteccaoAtualizada.getTipoEPI());
        deteccaoExistente.setDetectado(deteccaoAtualizada.getDetectado());
        deteccaoExistente.setConfianca(deteccaoAtualizada.getConfianca());
        deteccaoExistente.setTimestamp(deteccaoAtualizada.getTimestamp());
        deteccaoExistente.setZonaRisco(deteccaoAtualizada.getZonaRisco());
        return deteccaoEPIRepository.save(deteccaoExistente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        deteccaoEPIRepository.deleteById(id);
    }

}
