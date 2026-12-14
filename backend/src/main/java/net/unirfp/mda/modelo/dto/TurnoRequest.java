package net.unirfp.mda.modelo.dto;

import java.time.LocalDateTime;

public record TurnoRequest(
		 LocalDateTime fechaHora,
	     String tarea,
	     Integer idMinisterio,
	     Integer idUsuario){

}
