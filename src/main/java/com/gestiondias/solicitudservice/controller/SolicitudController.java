package com.gestiondias.solicitudservice.controller;

import com.gestiondias.solicitudservice.model.Solicitud;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.gestiondias.solicitudservice.service.SolicitudService;

import java.util.List;

@RestController
@RequestMapping("/solicitud")
@RequiredArgsConstructor
public class SolicitudController {

    private final SolicitudService service;

    @PostMapping("/crear")
    public Solicitud crear(@RequestBody Solicitud s) {
        return service.crear(s);
    }

    @GetMapping("/listar")
    public List<Solicitud> listar() {
        return service.listar();
    }

    @GetMapping("/mis-solicitudes/{email}")
    public List<Solicitud> listarUsuario(@PathVariable String email) {
        return service.listarPorUsuario(email);
    }

    @PutMapping("/aprobar/{id}")
    public Solicitud aprobar(@PathVariable Long id) {
        return service.aprobar(id);
    }

    @PutMapping("/rechazar/{id}")
    public Solicitud rechazar(@PathVariable Long id) {
        return service.rechazar(id);
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Solicitud eliminada correctamente";
    }
}
