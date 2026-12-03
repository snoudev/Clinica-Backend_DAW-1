package com.clinica.clinica_backend.service;

import com.clinica.clinica_backend.dto.*;
import com.clinica.clinica_backend.entity.Cita;
import com.clinica.clinica_backend.exception.RecursoNoEncontradoException;
import com.clinica.clinica_backend.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaService {

	private final CitaRepository citaRepository;
	
	public CitaService(CitaRepository citaRepository) {
	    this.citaRepository = citaRepository;
	}
	
	public List<CitaResponse> listarCitas() {
	    return citaRepository.findAll()
	            .stream()
	            .map(this::aRespuesta)
	            .toList();
	}
	
	public CitaResponse buscarCitaPorId(int idCita) {
		Cita cita = citaRepository.findById(idCita)
				.orElseThrow(() -> new RecursoNoEncontradoException(
						"La cita no existe"));

		return aRespuesta(cita);
	}
	
	private CitaResponse aRespuesta(Cita cita) {

	    return new CitaResponse(
	            cita.getIdCita(),

	            cita.getPaciente().getIdPaciente(),
	            cita.getPaciente().getNombre(),
	            cita.getPaciente().getApellido(),
	            cita.getPaciente().getDni(),

	            cita.getMedico().getIdEmpleado(),
	            cita.getMedico().getNombre(),
	            cita.getMedico().getApellido(),

	            cita.getMedico().getEspecialidad().getNombre(),

	            cita.getFechaHoraCita(),
	            cita.getFechaRegistro(),

	            cita.getEstadoCita().getNombreEstado(),

	            cita.getUsuarioRegistro().getEmpleado().getNombre(),
	            cita.getUsuarioRegistro().getEmpleado().getApellido(),
	            cita.getUsuarioRegistro().getCorreo()
	    );
	}
}