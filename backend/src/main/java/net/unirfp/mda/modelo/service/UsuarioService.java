package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Usuario;

public interface UsuarioService {
	Usuario buscarPorEmail(String email);
	List <Usuario> buscarPorRolNombre(String rol);
	List<Usuario>buscarPorPrimerApellidoContieneIgnoreCase(String txt);
	boolean buscarExistePorEmail(String email);
	List<Usuario>buscarSinMinisterio();

}
