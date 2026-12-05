package net.unirfp.mda.modelo.dto;

import java.time.LocalDateTime;

import net.unirfp.mda.modelo.entidades.Inscripcion;

public record InscripcionDto(
		Integer idInscripcion,
		String nombre,
		String primerApellido,
		String segundoApellido,
		String email,
		LocalDateTime fechaInscripcion,
		String estado,
		Integer idEvento,
		String tituloEvento,
		boolean registrado) {

	public static InscripcionDto convertA(Inscripcion inscripcion) {
		boolean registrado = inscripcion.getUsuario()!=(null);
							//esta registrado si su usuario no es nulo
		return new InscripcionDto(
				inscripcion.getIdInscripcion(),
				inscripcion.getNombre(),
				inscripcion.getPrimerApellido(),
				inscripcion.getSegundoApellido(),
				inscripcion.getEmail(),
				inscripcion.getFechaInscripcion(),
				inscripcion.getEstado(),
				inscripcion.getEvento().getIdEvento(),
				inscripcion.getEvento().getTitulo(),
				registrado);
	}
	
	
	
}
