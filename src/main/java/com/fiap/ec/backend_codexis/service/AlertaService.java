package com.fiap.ec.backend_codexis.service;

import com.fiap.ec.backend_codexis.model.Alerta;
import com.fiap.ec.backend_codexis.repository.AlertaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertaService {

    private final AlertaRepository alertaRepository;

    public AlertaService(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public Alerta salvar(Alerta alerta) {
        return alertaRepository.save(alerta);
    }

    public List<Alerta> listar() {
        return alertaRepository.findAll();
    }

    public Alerta buscarPorId(Long id) {
        return alertaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alerta nao encontrado"));
    }

    public Alerta atualizar(Long id, Alerta alertaAtualizado) {
        Alerta alertaExistente = buscarPorId(id);
        alertaExistente.setCamera(alertaAtualizado.getCamera());
        alertaExistente.setDescricao(alertaAtualizado.getDescricao());
        alertaExistente.setTipoAlerta(alertaAtualizado.getTipoAlerta());
        alertaExistente.setResolvido(alertaAtualizado.getResolvido());
        alertaExistente.setTimestamp(alertaAtualizado.getTimestamp());
        return alertaRepository.save(alertaExistente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        alertaRepository.deleteById(id);
    }

}
