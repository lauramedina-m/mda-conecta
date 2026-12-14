package net.unirfp.mda.modelo.dto;

import java.time.LocalDateTime;

import net.unirfp.mda.modelo.entidades.Turno;

// Respuesta sencilla para Angular: enviamos los nombres e identificadores necesarios,
// no toda la estructura interna de las entidades JPA.
public record TurnoDto(Integer idTurno, LocalDateTime fechaHora, String tarea, Integer idMinisterio,
		String nombreMinisterio, Integer idUsuario, String nombreUsuario) {

	public static TurnoDto convertir(Turno turno) {
		Integer idMinisterio = null;
		String nombreMinisterio = null;
		if (turno.getMinisterio() != null) {
			idMinisterio = turno.getMinisterio().getIdMinisterio();
			nombreMinisterio = turno.getMinisterio().getNombre();
		}

		Integer idUsuario = null;
		String nombreUsuario = null;
		if (turno.getUsuario() != null) {
			idUsuario = turno.getUsuario().getIdUsuario();
			nombreUsuario = turno.getUsuario().getNombre() + " " + turno.getUsuario().getPrimerApellido();
		}

		return new TurnoDto(turno.getIdTurno(), turno.getFechaHora(), turno.getTarea(), idMinisterio, nombreMinisterio,
				idUsuario, nombreUsuario);
	}
}
