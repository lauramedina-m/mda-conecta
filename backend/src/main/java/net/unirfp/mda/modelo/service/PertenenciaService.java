package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Pertenencia;

public interface PertenenciaService {
	List<Pertenencia>buscarPorIdMinisterio(int idMinisterio);
	List<Pertenencia>buscarPorIdUsuario(int idUsuario);
	boolean buscarSiExistePorUsuarioyMinisterio(int idUsuario, int idMinisterio);
	
}
