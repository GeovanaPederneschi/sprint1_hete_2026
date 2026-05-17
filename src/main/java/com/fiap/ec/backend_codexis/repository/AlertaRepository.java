package com.fiap.ec.backend_codexis.repository;

import com.fiap.ec.backend_codexis.model.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
}