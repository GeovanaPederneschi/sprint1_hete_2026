package com.fiap.ec.backend_codexis.repository;

import com.fiap.ec.backend_codexis.model.Camera;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CameraRepository extends JpaRepository<Camera, Long> {
}