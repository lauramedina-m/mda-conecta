package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.service.UsuarioService;

@RestController
@RequestMapping("/usuario")
@CrossOrigin(origins = "*")
public class UsuarioRestController {
	private UsuarioService usuService;
	
	public UsuarioRestController (UsuarioService usuService) {
		this.usuService = usuService;
	}
	
	@GetMapping("/email/{email}")
	public Usuario porEmail (@PathVariable String email) {
		return usuService.buscarPorEmail(email);
	}
	
	@GetMapping("/rol/{rol}")
	public List<Usuario> buscarPorRolNombre(@PathVariable String rol){
		return usuService.buscarPorRolNombre(rol);
	}
	
	@GetMapping("/primerApellido/{txt}")
	public List<Usuario>porPrimerApellidoContieneIgnoreCase(@PathVariable String txt){
		return usuService.buscarPorPrimerApellidoContieneIgnoreCase(txt);
	}
	
	@GetMapping("/existeEmail/{email}")
	public boolean buscarExistePorEmail(@PathVariable String email) {
		return usuService.buscarExistePorEmail(email);
	}
	
	@GetMapping("/sinMinisterio")
	public List<Usuario>buscarSinMinisterio(){
		return usuService.buscarSinMinisterio();
	}
	
}
