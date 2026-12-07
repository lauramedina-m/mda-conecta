package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Pertenencia;

public interface PertenenciaService {
	public List<Pertenencia> listarTodas();
	public List<Pertenencia>buscarPorIdMinisterio(int idMinisterio);
	public List<Pertenencia>buscarPorIdUsuario(int idUsuario);
	public Pertenencia asignar(int idUsuario, int idMinisterio);
	public boolean eliminarPorUsuarioYMinisterio (int idUsuario, int idMinisterio);
	
	
}
