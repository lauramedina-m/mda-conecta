package net.unirfp.mda.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import net.unirfp.mda.modelo.entidades.Rol;

public interface RolRepository extends JpaRepository<Rol, Integer>{
	
	Rol findByNombre(String nombre);
}
