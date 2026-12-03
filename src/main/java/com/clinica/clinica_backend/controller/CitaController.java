
package com.clinica.clinica_backend.controller;

import com.clinica.clinica_backend.dto.CitaResponse;
import com.clinica.clinica_backend.service.CitaService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/citas")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping
    public List<CitaResponse> listar() {
        return citaService.listarCitas();
    }

    @GetMapping("/{idCita}")
    public CitaResponse buscarPorId(@PathVariable int idCita) {
        return citaService.buscarCitaPorId(idCita);
    }
}
