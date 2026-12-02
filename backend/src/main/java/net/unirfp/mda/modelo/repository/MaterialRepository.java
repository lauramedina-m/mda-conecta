package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Material;
import java.time.LocalDate;


public interface MaterialRepository extends JpaRepository<Material, Integer>{

	List<Material> findByFechaSubida(LocalDate fechaSubida);
	
}
