package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Rol;
import net.unirfp.mda.modelo.repository.RolRepository;


@RestController
@RequestMapping("/rol")
@CrossOrigin(origins = "*")
public class RolRestController {
	
	private RolRepository rolRepo;
	
	public RolRestController(RolRepository rolRepo) {
		this.rolRepo=rolRepo;
	}
	
	@GetMapping("/")
	public List <Rol> todos(){
		return rolRepo.findAll();
	}
	
	
	@GetMapping("/{nombre}")
	public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
		Rol rol = rolRepo.findByNombre(nombre.toUpperCase());

        if (rol == null) {
            return ResponseEntity.status(404).body("Rol no existe");
        }

        return ResponseEntity.status(200).body(rol);
				
	}

}
