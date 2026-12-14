package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.dto.TurnoRequest;
import net.unirfp.mda.modelo.entidades.Ministerio;
import net.unirfp.mda.modelo.entidades.Turno;
import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.MinisterioRepository;
import net.unirfp.mda.modelo.repository.TurnoRepository;
import net.unirfp.mda.modelo.repository.UsuarioRepository;

@Service
public class TurnoServiceImpl implements TurnoService {

	private final TurnoRepository turnoRepository;
	private final MinisterioRepository ministerioRepository;
	private final UsuarioRepository usuarioRepository;

	public TurnoServiceImpl(TurnoRepository turnoRepository, MinisterioRepository ministerioRepository,
			UsuarioRepository usuarioRepository) {
		this.turnoRepository = turnoRepository;
		this.ministerioRepository = ministerioRepository;
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public List<Turno> listar(Integer idMinisterio, Integer idUsuario) {
		if (idMinisterio != null && idUsuario != null) {
			return turnoRepository.findByMinisterio_IdMinisterioAndUsuario_IdUsuarioOrderByFechaHoraAsc(idMinisterio,
					idUsuario);
		}
		if (idMinisterio != null) {
			return turnoRepository.findByMinisterio_IdMinisterioOrderByFechaHoraAsc(idMinisterio);
		}
		if (idUsuario != null) {
			return turnoRepository.findByUsuario_IdUsuarioOrderByFechaHoraAsc(idUsuario);
		}
		return turnoRepository.findAllByOrderByFechaHoraAsc();
	}

	@Override
	public Turno buscarUno(Integer idTurno) {
		return turnoRepository.findById(idTurno).orElse(null);
	}

	@Override
	public Turno crear(TurnoRequest datos) {
		return guardar(null, datos);
	}

	@Override
	public Turno actualizar(Integer idTurno, TurnoRequest datos) {
		return guardar(idTurno, datos);
	}

	private Turno guardar(Integer idTurno, TurnoRequest datos) {
		if (datos == null || datos.fechaHora() == null || datos.tarea() == null || datos.tarea().isBlank()
				|| datos.tarea().length() > 200 || datos.idMinisterio() == null) {
			return null;
		}

		Ministerio ministerio = ministerioRepository.findById(datos.idMinisterio()).orElse(null);
		if (ministerio == null) {
			return null;
		}

		Usuario usuario = null;
		if (datos.idUsuario() != null) {
			usuario = usuarioRepository.findById(datos.idUsuario()).orElse(null);
			if (usuario == null) {
				return null;
			}
		}

		Turno turno;
		if (idTurno == null) {
			turno = new Turno();
		} else {
			turno = turnoRepository.findById(idTurno).orElse(null);
			if (turno == null) {
				return null;
			}
		}

		turno.setFechaHora(datos.fechaHora());
		turno.setTarea(datos.tarea().trim());
		turno.setMinisterio(ministerio);
		turno.setUsuario(usuario);
		return turnoRepository.save(turno);
	}

	@Override
	public boolean eliminar(Integer idTurno) {
		if (!turnoRepository.existsById(idTurno)) {
			return false;
		}
		turnoRepository.deleteById(idTurno);
		return true;
	}
}
