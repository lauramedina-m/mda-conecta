package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Pertenencia;
import net.unirfp.mda.modelo.service.PertenenciaService;

@RestController
@RequestMapping("/pertenencias")
@CrossOrigin(origins = "*")
public class PertenenciaRestController {
	
	private PertenenciaService pService;
	
	public PertenenciaRestController(PertenenciaService pService) {
		this.pService=pService;
	}
	
	@GetMapping("/")
    public ResponseEntity<?> listarTodas() {
        return ResponseEntity.status(200).body(pService.listarTodas());
    }
	
	@GetMapping("/ministerio/{idMinisterio}")
	public List<Pertenencia>buscarPorIdMinisterio(@PathVariable int idMinisterio) {
		return pService.buscarPorIdMinisterio(idMinisterio);
	}  
	
	@GetMapping("/idUsuario/{idUsuario}")
	public List<Pertenencia>buscarPorIdUsuario(@PathVariable int idUsuario) {
		return pService.buscarPorIdUsuario(idUsuario);   
	}
	
	@PostMapping("/asignar/{idUsuario}/{idMinisterio}")
	public ResponseEntity<?> asignar(@PathVariable int idUsuario, @PathVariable int idMinisterio){
		Pertenencia creada = pService.asignar(idUsuario, idMinisterio);
		if (creada == null) {
			return ResponseEntity.status(400).body("El usuario o ministerio no existe, o ya pertenece a ese ministerio");
		}
		return ResponseEntity.status(201).body("Usuario asignado con exito");
	}
	
	@DeleteMapping("/baja/{idUsuario}/{idMinisterio}")
	public ResponseEntity<?> darDeBaja(@PathVariable int idUsuario, @PathVariable int idMinisterio){
		boolean eliminado = pService.eliminarPorUsuarioYMinisterio(idUsuario, idMinisterio);
		if(!eliminado) {
			return ResponseEntity.status(404).body("El usuario no pertenece a ese ministerio");
		}
		return ResponseEntity.status(200).body("Usuario dado de baja del ministerio correctamente");
	}
 
}
