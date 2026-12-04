package net.unirfp.mda.modelo.service;


import java.util.List;

import net.unirfp.mda.modelo.entidades.Rol;

public interface RolService{
	List<Rol> todos();
	Rol buscarPorNombre(String nombre);
	Rol buscarPorId(int id);
}
