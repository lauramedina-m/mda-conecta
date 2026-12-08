package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Usuario;

public interface UsuarioService {
	List<Usuario> listarTodos();
	Usuario buscarPorId(int id);
	List<Usuario> listarPorRol(String nombreRol);
	Usuario registrar(Usuario nuevoUsuario);
	Usuario login(String email, String password);
	Usuario actualizar(int id, Usuario datosNuevos);
	Usuario cambiarRol(int idUsuario, String rolName);
	Usuario buscarPorEmail(String email);
	List<Usuario>buscarPorPrimerApellidoContieneIgnoreCase(String txt);
	boolean buscarExistePorEmail(String email);
	List<Usuario>buscarSinMinisterio();
	boolean eliminar(int id);

}
