package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuario")
@CrossOrigin(origins = "*")
public class UsuarioRestController {
	private UsuarioRepository usuRepo;
	
	public UsuarioRestController (UsuarioRepository usuRepo) {
		this.usuRepo = usuRepo;
	}
	
	@GetMapping("/email/{email}")
	public Usuario porEmail (@PathVariable String email) {
		return usuRepo.findByEmail(email);
	}
	
	@GetMapping("/rol/{rol}")
	public List<Usuario> buscarPorRolNombre(@PathVariable String rol){
		return usuRepo.findByRolNombre(rol);
	}
	
	@GetMapping("/primerApellido/{txt}")
	public List<Usuario>porPrimerApellidoContieneIgnoreCase(@PathVariable String txt){
		return usuRepo.findByPrimerApellidoContainingIgnoreCase(txt);
	}
	
	@GetMapping("/existeEmail/{email}")
	public boolean buscarExistePorEmail(@PathVariable String email) {
		return usuRepo.existsByEmail(email);
	}
	
	@GetMapping("/sinMinisterio")
	public List<Usuario>buscarSinMinisterio(){
		return usuRepo.findMiembrosSinMinisterio();
	}
	
}
