package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Material;
import java.time.LocalDate;
import java.time.LocalDateTime;


public interface MaterialRepository extends JpaRepository<Material, Integer>{

	List<Material> findAllByOrderByFechaSubidaDesc();

    List<Material> findByMinisterio_IdMinisterioOrderByFechaSubidaDesc(Integer idMinisterio);
}
