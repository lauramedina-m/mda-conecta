package net.unirfp.mda.modelo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Evento;

public interface EventoRepository extends JpaRepository<Evento, Integer>{
	
	//List<Evento> findByFechaHoraAfterOrderByFechaHoraAsc(LocalDateTime ahora);
	
	
	
	
}
