package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Ministerio;

public interface MinisterioService {
	public List<Ministerio> listarTodos();
	public Ministerio buscarPorId(int id);
	public Ministerio crear(Ministerio ministerio);
	public Ministerio actualizar(int id, Ministerio datosNuevos);
	public boolean eliminar(int id);
}
