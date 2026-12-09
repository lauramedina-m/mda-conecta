package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Rol;
import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.RolRepository;
import net.unirfp.mda.modelo.repository.UsuarioRepository;
@Service
public class UsuarioServiceImpl implements UsuarioService {

	private UsuarioRepository usuarioRepo;
	private RolRepository rolRepo;
	
	public UsuarioServiceImpl (UsuarioRepository usuarioRepo, RolRepository rolRepo) {
		this.usuarioRepo = usuarioRepo;
		this.rolRepo = rolRepo;
	}

	@Override
	public List<Usuario> listarTodos() {
		return usuarioRepo.findAll();
	}

	@Override
	public Usuario buscarPorId(int id) {
		return usuarioRepo.findById(id).orElse(null);
	}

	@Override
	public List<Usuario> listarPorRol(String nombreRol) {
		return usuarioRepo.findByRolNombre(nombreRol.toUpperCase());
	}
	
	@Override
	public Usuario buscarPorEmail(String email) {
		return usuarioRepo.findByEmail(email);
	}

	@Override
	public List<Usuario> buscarPorPrimerApellidoContieneIgnoreCase(String txt) {
		return usuarioRepo.findByPrimerApellidoContainingIgnoreCase(txt);
	}

	@Override
	public boolean buscarExistePorEmail(String email) {
		return usuarioRepo.existsByEmail(email);
	}

	@Override
	public List<Usuario> buscarSinMinisterio() {
		return usuarioRepo.findMiembrosSinMinisterio();
	}

	@Override
	public Usuario registrar(Usuario nuevoUsuario) {
		if(usuarioRepo.existsByEmail(nuevoUsuario.getEmail())) {
			return null;
		}
		if(nuevoUsuario.getRol()== null){
			Rol rolMiembro = rolRepo.findByNombre("MIEMBRO");
			nuevoUsuario.setRol(rolMiembro);
		}
		return usuarioRepo.save(nuevoUsuario);
	}

	@Override
	public Usuario login(String email, String password) {
		Usuario usuario = usuarioRepo.findByEmail(email);
		if(usuario == null) {
			return null;
		}
		if(!usuario.getPassword().equals(password)) {
			return null;
		}
		return usuario;
	}

	@Override
	public Usuario actualizar(int id, Usuario datosNuevos) {
		Usuario usuario = usuarioRepo.findById(id).orElse(null);
		if(usuario == null) {
			return null;
		}
		usuario.setNombre(datosNuevos.getNombre());
		usuario.setPrimerApellido(datosNuevos.getPrimerApellido());
		usuario.setSegundoApellido(datosNuevos.getSegundoApellido());
		
		if(datosNuevos.getPassword() != null && !datosNuevos.getPassword().isEmpty()) {
			usuario.setPassword(datosNuevos.getPassword());
		}
		if(datosNuevos.getRol() != null) {
			usuario.setRol(datosNuevos.getRol());
		}
		return usuarioRepo.save(usuario);
	}

	@Override
	public Usuario cambiarRol(int idUsuario, String rolName) {
		Usuario usuario = usuarioRepo.findById(idUsuario).orElse(null);
        Rol rol = rolRepo.findByNombre(rolName.toUpperCase());
        if (usuario == null || rol == null) {
            return null;
        }
        usuario.setRol(rol);
        return usuarioRepo.save(usuario);
	}

	@Override
	public boolean eliminar(int id) {
		if(!usuarioRepo.existsById(id)) {
			return false;
		}
		usuarioRepo.deleteById(id);
		return true;
	}



}
