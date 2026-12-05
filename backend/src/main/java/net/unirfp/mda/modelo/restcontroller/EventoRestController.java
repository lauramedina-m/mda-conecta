package net.unirfp.mda.modelo.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import net.unirfp.mda.modelo.dto.EventoDto;
import net.unirfp.mda.modelo.entidades.Evento;
import net.unirfp.mda.modelo.service.EventoService;

@RestController
@RequestMapping("/eventos")
@CrossOrigin(origins = "*")
public class EventoRestController {

	private final EventoService eventoService;

	public EventoRestController(EventoService eventoService) {
		this.eventoService = eventoService;
	}

	@GetMapping
	public List<EventoDto> todos() {
		List<EventoDto> resultado = new ArrayList<>();
		for (Evento evento : eventoService.buscarTodos()) {
			resultado.add(EventoDto.convertA(evento)); // lo convierto y lo añado
		}
		return resultado;
	}

	@GetMapping("/proximos")
	public List<Evento> proximos() {
		return eventoService.buscarProximos();
	}

	// /eventos/sin-inscripciones
	@GetMapping("/sin-inscripciones")
	public List<Evento> sinInscripciones() {
		return eventoService.buscarSinInscripciones();
	}

	@GetMapping("/ministerio/{idMinisterio}")
	public List<Evento> porMinisterio(@PathVariable int idMinisterio) {
		return eventoService.buscarPorMinisterio(idMinisterio);
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> uno(@PathVariable int id) {
		Evento evento = eventoService.buscarUno(id);
		if (evento == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese evento");
		} else {
			return ResponseEntity.ok(EventoDto.convertA(evento)); // convertimos antes de enviar
		}
	}

	@PostMapping
	public ResponseEntity<?> alta(@RequestBody Evento evento) {
		evento.setIdEvento(null); // forzar INSERT
		Evento guardado = eventoService.insertOne(evento);
		if (guardado == null) {
			return ResponseEntity.badRequest().body("No se ha podido crear el evento");
		} else {
			return ResponseEntity.status(HttpStatus.CREATED).body(EventoDto.convertA(guardado));
		}
	}

	@PutMapping
	public ResponseEntity<?> modificar(@RequestBody Evento evento) {
		Evento modificado = eventoService.updateOne(evento);
		if (modificado == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese evento");
		} else {
			return ResponseEntity.ok(EventoDto.convertA(modificado));
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> borrar(@PathVariable int id) {
		if (eventoService.deleteOne(id)) {
			return ResponseEntity.ok("Evento eliminado");
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("No se ha podido borrar: no existe o tiene inscripciones");
		}
	}

}