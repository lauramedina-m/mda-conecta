package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioRestController {
	private UsuarioService usuService;
	
	public UsuarioRestController (UsuarioService usuService) {
		this.usuService= usuService;
	}
	
	@GetMapping("/")
    public ResponseEntity<?> listarTodos() {
        return ResponseEntity.status(200).body(usuService.listarTodos());
    }
	
	@GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        Usuario usuario = usuService.buscarPorId(id);
        if (usuario == null) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }
        return ResponseEntity.status(200).body(usuario);
    }
	
	@GetMapping("/rol/{nombreRol}")
    public ResponseEntity<?> listarPorRol(@PathVariable String nombreRol) {
        return ResponseEntity.status(200).body(usuService.listarPorRol(nombreRol));
    }
	
	@GetMapping("/email/{email}")
	public ResponseEntity<?> porEmail (@PathVariable String email) {
		Usuario usuario = usuService.buscarPorEmail(email);
		if(usuario == null) {
			return ResponseEntity.status(404).body("No hay ningun usuario asignado a ese email");
		}
		return ResponseEntity.status(200).body(usuario);
	}
	
	
	@GetMapping("/primerApellido/{txt}")
	public List<Usuario>porPrimerApellidoContieneIgnoreCase(@PathVariable String txt){
		return usuService.buscarPorPrimerApellidoContieneIgnoreCase(txt);
	}
	
	
	@GetMapping("/sinMinisterio")
	public List<Usuario>buscarSinMinisterio(){
		return usuService.buscarSinMinisterio();
	}

	
}
