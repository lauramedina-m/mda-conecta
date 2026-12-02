package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Integer>{
	
	//List<Inscripcion> findByUsuarioIsNull();
	//List<Inscripcion> findByEventoId(int idEvento);

}
