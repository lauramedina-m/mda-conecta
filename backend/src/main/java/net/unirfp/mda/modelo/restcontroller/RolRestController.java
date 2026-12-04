package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Rol;
import net.unirfp.mda.modelo.service.RolService;


@RestController
@RequestMapping("/rol")
@CrossOrigin(origins = "*")
public class RolRestController {
	
	private RolService rolService;
	
	public RolRestController(RolService rolService) {
		this.rolService=rolService;
	}
	
	@GetMapping("/")
	public List <Rol> todos(){
		return rolService.todos();
	}
	
	
	@GetMapping("/nombre/{nombre}")
	public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
		Rol rol = rolService.buscarPorNombre(nombre);

        if (rol == null) {
            return ResponseEntity.status(404).body("Rol no existe");
        }

        return ResponseEntity.status(200).body(rol);
				
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<?> buscarPorId(@PathVariable int id) {
		Rol rol = rolService.buscarPorId(id);
		if(rol==null) {
			return ResponseEntity.status(404).body("Rol no encontrado");
		}
		return ResponseEntity.status(200).body(rol);
	}

}
