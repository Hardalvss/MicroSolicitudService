package com.gestiondias.solicitudservice.service;

import com.gestiondias.solicitudservice.model.Solicitud;
import com.gestiondias.solicitudservice.repository.SolicitudRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SolicitudService {

    private final SolicitudRepository repository;

    // ================================
    // ✔ CREAR SOLICITUD
    // ================================
    public Solicitud crear(Solicitud s) {

        if (s.getTipo() == null) {
            throw new RuntimeException("El tipo es obligatorio");
        }

        String tipo = s.getTipo().toUpperCase();

        // ========== COMPENSADO POR HORAS ==========
        if (tipo.equals("COMPENSADO")) {

            if (s.getFechaInicio() == null) {
                throw new RuntimeException("Compensado requiere fechaInicio");
            }

            if (s.getHoras() == null || s.getHoras() <= 0) {
                throw new RuntimeException("Debes ingresar las horas");
            }

            s.setFechaFin(null);
            s.setDiasSolicitados(0);
            s.setEstado("PENDIENTE");

            return repository.save(s);
        }

        // ========== VACACIONES ==========
        if (tipo.equals("VACACIONES")) {

            if (s.getFechaInicio() == null || s.getFechaFin() == null) {
                throw new RuntimeException("Vacaciones requieren fechaInicio y fechaFin");
            }

            if (s.getFechaFin().isBefore(s.getFechaInicio())) {
                throw new RuntimeException("fechaFin debe ser después de fechaInicio");
            }

            int dias = s.getFechaFin().compareTo(s.getFechaInicio()) + 1;

            s.setHoras(null);
            s.setDiasSolicitados(dias);
            s.setEstado("PENDIENTE");

            return repository.save(s);
        }

        // ========== PERMISO (1 día) ==========
        if (tipo.equals("PERMISO")) {

            if (s.getFechaInicio() == null) {
                throw new RuntimeException("Permiso requiere fechaInicio");
            }

            s.setHoras(null);
            s.setDiasSolicitados(1);
            s.setEstado("PENDIENTE");

            return repository.save(s);
        }

        throw new RuntimeException("Tipo de solicitud inválido");
    }

    public List<Solicitud> listar() {
        return repository.findAll();
    }


    public List<Solicitud> listarPorUsuario(String email) {
        return repository.findByEmailUsuario(email);
    }

    
    public Solicitud aprobar(Long id) {
        Solicitud s = obtener(id);
        s.setEstado("APROBADO");
        return repository.save(s);
    }


    public Solicitud rechazar(Long id) {
        Solicitud s = obtener(id);
        s.setEstado("RECHAZADO");
        return repository.save(s);
    }


    public Solicitud obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));
    }

 
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
