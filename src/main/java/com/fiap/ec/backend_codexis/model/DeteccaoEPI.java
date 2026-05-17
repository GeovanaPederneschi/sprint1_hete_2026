package com.fiap.ec.backend_codexis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "deteccoes_epi")
public class DeteccaoEPI {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "camera_id")
    private Camera camera;

    private String tipoEPI;

    private Boolean detectado;

    private Double confianca;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    private String zonaRisco;

}