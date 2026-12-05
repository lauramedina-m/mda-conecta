package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Evento;
import net.unirfp.mda.modelo.entidades.Inscripcion;
import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.EventoRepository;
import net.unirfp.mda.modelo.repository.InscripcionRepository;
import net.unirfp.mda.modelo.repository.UsuarioRepository;

@Service
public class InscripcionServiceImpl implements InscripcionService {

	private final InscripcionRepository inscripcionRepository;
	private final EventoRepository eventoRepository;
	private final UsuarioRepository usuarioRepository;

	public InscripcionServiceImpl(InscripcionRepository inscripcionRepository, EventoRepository eventoRepository,
			UsuarioRepository usuarioRepository) {
		this.inscripcionRepository = inscripcionRepository;
		this.eventoRepository = eventoRepository;
		this.usuarioRepository = usuarioRepository;
	}

	@Override
	public List<Inscripcion> buscarTodas() {

		return inscripcionRepository.findAll();
	}

	@Override
	public Inscripcion buscarUno(int idInscripcion) {

		return inscripcionRepository.findById(idInscripcion).orElse(null);
	}

	@Override
	public List<Inscripcion> buscarPorEvento(int idEvento) {

		return inscripcionRepository.findByEvento_IdEventoOrderByFechaInscripcionAsc(idEvento);
	}

	@Override
	public long contarPorEvento(int idEvento) {

		return inscripcionRepository.countByEvento_IdEvento(idEvento);
	}

	@Override
	public List<Inscripcion> buscarPorEstado(String estado) {
		// TODO Auto-generated method stub
		return inscripcionRepository.findByEstado(estado);
	}

	@Override
	public Inscripcion inscribir(Inscripcion inscripcion) {
		// 1. ¿Viene el evento y existe?
		if (inscripcion.getEvento() == null || inscripcion.getEvento().getIdEvento() == null) {
			return null;
		}
		Evento evento = eventoRepository.findById(inscripcion.getEvento().getIdEvento()).orElse(null);
		if (evento == null) {
			return null;
		}

		// 2. ¿Usuario registrado o visitante?
		if (inscripcion.getUsuario() != null && inscripcion.getUsuario().getIdUsuario() != null) {

			// --- REGISTRADO ---
			Usuario usuario = usuarioRepository.findById(inscripcion.getUsuario().getIdUsuario()).orElse(null);
			if (usuario == null) {
				return null; // ese usuario no existe
			}
			if (inscripcionRepository.existsByUsuario_IdUsuarioAndEvento_IdEvento(usuario.getIdUsuario(),
					evento.getIdEvento())) {
				return null; // ya está inscrito
			}
			// copiamos sus datos de la cuenta (no nos fiamos de lo que escriba)
			inscripcion.setUsuario(usuario);
			inscripcion.setNombre(usuario.getNombre());
			inscripcion.setPrimerApellido(usuario.getPrimerApellido());
			inscripcion.setSegundoApellido(usuario.getSegundoApellido());
			inscripcion.setEmail(usuario.getEmail());

		} else {

			// --- VISITANTE ---
			if (inscripcion.getNombre() == null || inscripcion.getNombre().isBlank()
					|| inscripcion.getPrimerApellido() == null || inscripcion.getPrimerApellido().isBlank()
					|| inscripcion.getEmail() == null || inscripcion.getEmail().isBlank()) {
				return null; // faltan datos obligatorios
			}
			if (inscripcionRepository.existsByEmailAndEvento_IdEvento(inscripcion.getEmail(), evento.getIdEvento())) {
				return null; // ese email ya está inscrito
			}
			inscripcion.setUsuario(null);
		}

		// 3. Datos que pone el servidor, no el formulario
		inscripcion.setIdInscripcion(null); // forzar INSERT
		inscripcion.setEvento(evento); // el evento completo de la BBDD
		inscripcion.setEstado("CONFIRMADA"); // estado inicial

		// 4. Guardar
		try {
			return inscripcionRepository.save(inscripcion);
		} catch (Exception e) {
			System.out.println("No se ha podido inscribir: " + e.getMessage());
			return null;
		}
	}

	@Override
	public Inscripcion cambiarEstado(int idInscripcion, String estado) {
		Inscripcion inscripcion = inscripcionRepository.findById(idInscripcion).orElse(null);
		if (inscripcion == null) {
			return null;
		} else {
			inscripcion.setEstado(estado);
			return inscripcionRepository.save(inscripcion);
		}
	}

	@Override
	public boolean deleteOne(int idInscripcion) {

		if (!inscripcionRepository.existsById(idInscripcion)) {
			return false;
		}

		try {
			inscripcionRepository.deleteById(idInscripcion);
			return true;
		} catch (Exception e) {
			System.out.println("No se puede borrar la inscripcion " + e.getMessage());
			return false;
		}

	}

}