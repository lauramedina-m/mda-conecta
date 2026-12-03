package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.UsuarioRepository;
@Service
public class UsuarioServiceImpl implements UsuarioService {

	private UsuarioRepository usuarioRepo;
	
	public UsuarioServiceImpl (UsuarioRepository usuarioRepo) {
		this.usuarioRepo = usuarioRepo;
	}
	
	@Override
	public Usuario buscarPorEmail(String email) {
		return usuarioRepo.findByEmail(email);
	}

	@Override
	public List<Usuario> buscarPorRolNombre(String rol) {
		return usuarioRepo.findByRolNombre(rol);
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



}
