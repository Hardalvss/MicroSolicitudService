package com.gestiondias.solicitudservice.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emailUsuario;

    private String tipo;       // COMPENSADO / VACACIONES / PERMISO
    private String motivo;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    private Integer horas;     // SOLO para COMPENSADO POR HORAS

    private int diasSolicitados;
    private String estado;     // PENDIENTE / APROBADO / RECHAZADO
}

