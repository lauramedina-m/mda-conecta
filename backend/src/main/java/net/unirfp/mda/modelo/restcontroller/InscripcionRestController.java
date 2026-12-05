package net.unirfp.mda.modelo.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.dto.InscripcionDto;
import net.unirfp.mda.modelo.entidades.Inscripcion;
import net.unirfp.mda.modelo.service.InscripcionService;

@RestController
@RequestMapping("/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionRestController {

	private final InscripcionService inscripcionService;

	public InscripcionRestController(InscripcionService inscripcionService) {
		this.inscripcionService = inscripcionService;
	}

	// 1. GET /inscripciones
	@GetMapping
	public List<InscripcionDto> todas() {
		List<InscripcionDto> resultado = new ArrayList<>();
		for (Inscripcion inscripcion : inscripcionService.buscarTodas()) {
			resultado.add(InscripcionDto.convertA(inscripcion));
		}
		return resultado;

	}

	@GetMapping("/{id}")
	public ResponseEntity<?> una(@PathVariable int id) {
		Inscripcion inscripcion = inscripcionService.buscarUno(id);
		if (inscripcion == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa inscripción");
		} else {
			return ResponseEntity.ok(InscripcionDto.convertA(inscripcion));
		}
	}

	@GetMapping("/evento/{idEvento}")
	public List<InscripcionDto> porEvento(@PathVariable int idEvento) {
		List<InscripcionDto> resultado = new ArrayList<>();
		for (Inscripcion inscripcion : inscripcionService.buscarPorEvento(idEvento)) {
			resultado.add(InscripcionDto.convertA(inscripcion));
		}

		return resultado;
	}

	@GetMapping("/evento/{idEvento}/total")
	public long totalPorEvento(@PathVariable int idEvento) {
		return inscripcionService.contarPorEvento(idEvento);
	}

	@GetMapping("/estado/{estado}")
	public List<InscripcionDto> porEstado(@PathVariable String estado) {
		List<InscripcionDto> resultado = new ArrayList<>();
		for (Inscripcion inscripcion : inscripcionService.buscarPorEstado(estado)) {
			resultado.add(InscripcionDto.convertA(inscripcion));
		}
		return resultado;
	}

	@PostMapping
	public ResponseEntity<?> inscribir(@RequestBody Inscripcion inscripcion) {
		Inscripcion guardada = inscripcionService.inscribir(inscripcion);
		if (guardada == null) {
			return ResponseEntity.badRequest().body("No se ha podido inscribir: el evento o el usuario no existen, "
					+ "ya está inscrito o faltan datos (nombre, primer apellido, email)");
		} else {
			return ResponseEntity.status(HttpStatus.CREATED).body(InscripcionDto.convertA(guardada));
		}
	}

	@PutMapping("/{id}/estado/{estado}")
	public ResponseEntity<?> cambiarEstado(@PathVariable int id, @PathVariable String estado) {
		Inscripcion inscripcion = inscripcionService.cambiarEstado(id, estado);
		if (inscripcion == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa inscripción");
		} else {
			return ResponseEntity.ok(InscripcionDto.convertA(inscripcion));
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> cancelar(@PathVariable int id) {
		if (inscripcionService.deleteOne(id)) {
			return ResponseEntity.ok("Inscripción cancelada");
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa inscripción");
		}
	}
}