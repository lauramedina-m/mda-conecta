package net.unirfp.mda.modelo.restcontroller;

import java.util.ArrayList;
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

import net.unirfp.mda.modelo.dto.LoginDto;
import net.unirfp.mda.modelo.dto.UsuarioDto;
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
	
	// Metodo privado para usar el UsuarioDto y evitar usar muchos bucles for
	private List<UsuarioDto> convertirLista(List<Usuario> usuarios) {
        List<UsuarioDto> listaDto = new ArrayList<>();
        for (Usuario u : usuarios) {
            listaDto.add(UsuarioDto.convertA(u));
        }
        return listaDto;
    }
	
	@GetMapping("/")
    public ResponseEntity<?> listarTodos() {
		List<Usuario> usuarios = usuService.listarTodos();
        return ResponseEntity.status(200).body(convertirLista(usuarios));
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
	
	@PostMapping("/")
	public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {
        Usuario registrado = usuService.registrar(usuario);
        if (registrado == null) {
        	return ResponseEntity.status(400).body("El email ya está registrado");
        }
        return ResponseEntity.status(201).body(registrado);
	
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginDto datosLogin) {
	    Usuario usuario = usuService.login(datosLogin.email(), datosLogin.password());
	    if (usuario == null) {
	        return ResponseEntity.status(401).body("Email o contraseña incorrectos");
	    }
	    return ResponseEntity.status(200).body(usuario);
	}
	
	@PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody Usuario datosNuevos) {
        Usuario actualizado = usuService.actualizar(id, datosNuevos);
        if (actualizado == null) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }
        return ResponseEntity.status(200).body(actualizado);
    }
	
	@PutMapping("/cambiarrol/{idUsuario}/{rolName}")
    public ResponseEntity<?> cambiarRol(@PathVariable int idUsuario, @PathVariable String rolName) {
        Usuario actualizado = usuService.cambiarRol(idUsuario, rolName);
        if (actualizado == null) {
            return ResponseEntity.status(404).body("Usuario o rol no encontrado");
        }
        return ResponseEntity.status(200).body(actualizado);
    }
	
	@DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        boolean eliminado = usuService.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }
        return ResponseEntity.status(200).body("Usuario eliminado correctamente");
    }
	
}
