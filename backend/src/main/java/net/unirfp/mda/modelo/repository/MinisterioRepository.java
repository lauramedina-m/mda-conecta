package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Ministerio;

public interface MinisterioRepository extends JpaRepository<Ministerio, Integer>{
	List<Ministerio> findAllByOrderByNombreAsc();
    Ministerio findByNombreIgnoreCase(String nombre);
}
