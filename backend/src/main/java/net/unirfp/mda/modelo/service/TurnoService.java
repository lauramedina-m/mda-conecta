package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.dto.TurnoRequest;
import net.unirfp.mda.modelo.entidades.Turno;

public interface TurnoService {
	 List<Turno> listar(Integer idMinisterio, Integer idUsuario);
	 Turno buscarUno(Integer idTurno);
	 Turno crear(TurnoRequest datos);
	 Turno actualizar(Integer idTurno, TurnoRequest datos);
	 boolean eliminar(Integer idTurno);
}
