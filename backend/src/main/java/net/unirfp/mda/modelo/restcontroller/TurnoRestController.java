package net.unirfp.mda.modelo.restcontroller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.dto.TurnoDto;
import net.unirfp.mda.modelo.dto.TurnoRequest;
import net.unirfp.mda.modelo.entidades.Turno;
import net.unirfp.mda.modelo.service.TurnoService;

@RestController
@RequestMapping("/turnos")
@CrossOrigin(origins = "*")
public class TurnoRestController {

	private final TurnoService turnoService;

	public TurnoRestController(TurnoService turnoService) {
		this.turnoService = turnoService;
	}

	// GET /api/turnos?ministerioId=2&usuarioId=5
	@GetMapping
	public List<TurnoDto> listar(@RequestParam(required = false) Integer ministerioId,
			@RequestParam(required = false) Integer usuarioId) {
		return turnoService.listar(ministerioId, usuarioId).stream().map(TurnoDto::convertir).toList();
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> uno(@PathVariable Integer id) {
		Turno turno = turnoService.buscarUno(id);
		if (turno == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese turno");
		}
		return ResponseEntity.ok(TurnoDto.convertir(turno));
	}

	@PostMapping
	public ResponseEntity<?> crear(@RequestBody TurnoRequest datos) {
		Turno creado = turnoService.crear(datos);
		if (creado == null) {
			return ResponseEntity.badRequest().body("Revisa la fecha, la tarea, el ministerio y el usuario asignado");
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(TurnoDto.convertir(creado));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody TurnoRequest datos) {
		Turno actualizado = turnoService.actualizar(id, datos);
		if (actualizado == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("No se ha podido actualizar: el turno, ministerio o usuario no existe");
		}
		return ResponseEntity.ok(TurnoDto.convertir(actualizado));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminar(@PathVariable Integer id) {
		if (!turnoService.eliminar(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese turno");
		}
		return ResponseEntity.ok("Turno eliminado correctamente");
	}
}
