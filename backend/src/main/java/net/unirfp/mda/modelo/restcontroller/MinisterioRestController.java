package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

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

import net.unirfp.mda.modelo.entidades.Ministerio;
import net.unirfp.mda.modelo.service.MinisterioService;

@RestController
@RequestMapping("/ministerios")
@CrossOrigin(origins = "*")
public class MinisterioRestController {
	
	private MinisterioService minisService;
	
	public MinisterioRestController(MinisterioService minisService) {
		this.minisService = minisService;
	}
	
	@GetMapping("/")
	public ResponseEntity<?> listarTodos () {
		return ResponseEntity.status(200).body(minisService.listarTodos());
	}
	
	@GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        Ministerio ministerio = minisService.buscarPorId(id);
        if (ministerio == null) {
            return ResponseEntity.status(404).body("Ministerio no encontrado");
        }
        return ResponseEntity.status(200).body(ministerio);
    }
	
	@PostMapping("/")
    public ResponseEntity<?> crear(@RequestBody Ministerio ministerio) {
        Ministerio creado = minisService.crear(ministerio);
        if (creado == null) {
            return ResponseEntity.status(400).body("Ya existe un ministerio con ese nombre");
        }
        return ResponseEntity.status(201).body(creado);
    }
	
	@PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody Ministerio datosNuevos) {
        Ministerio actualizado = minisService.actualizar(id, datosNuevos);
        if (actualizado == null) {
            return ResponseEntity.status(404).body("Ministerio no encontrado");
        }
        return ResponseEntity.status(200).body(actualizado);
    }
	
	@DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        boolean eliminado = minisService.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.status(404).body("Ministerio no encontrado");
        }
        return ResponseEntity.status(200).body("Ministerio eliminado correctamente");
    }
}
