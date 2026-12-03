package net.unirfp.mda.modelo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import net.unirfp.mda.modelo.entidades.Evento;

public interface EventoRepository extends JpaRepository<Evento, Integer>{
	
	/*
	 * 
	 * -- 9. Mostrar todos los eventos con su ministerio y creador.
			SELECT
			    e.titulo AS evento,
			    e.descripcion,
			    e.fecha_hora,
			    e.ubicacion,
			    m.nombre AS ministerio,
			    u.nombre AS creador
			FROM evento e
			INNER JOIN ministerio m ON e.id_ministerio = m.id
			LEFT JOIN usuario u ON e.creado_por = u.id
			ORDER BY e.fecha_hora;
	 
	 
	 * -- 13. Mostrar los eventos que no tienen ninguna inscripción.
			SELECT
			    e.id,
			    e.titulo,
			    e.fecha_hora
			FROM evento e
			LEFT JOIN inscripcion i ON e.id = i.evento_id
			WHERE i.id IS NULL;
			
			
		-- 22. Mostrar los próximos eventos.
			SELECT
			    titulo,
			    fecha_hora,
			    ubicacion
			FROM evento
			WHERE fecha_hora >= NOW()
			ORDER BY fecha_hora ASC;	
	 */
	
	
	// SQL 9: todos los eventos ordenados 
    List<Evento> findAllByOrderByFechaHoraAsc();
    

    // Eventos de un ministerio
    List<Evento> findByMinisterio_IdMinisterio(Integer idMinisterio);

    // SQL 13 eventos sin ninguna inscripcion
    @Query("select e from Evento e where not exists " +
           "(select i from Inscripcion i where i.evento = e)")
    List<Evento> buscarSinInscripciones();
	
    // SQL 22 próximos eventos 
    List<Evento> findByFechaHoraGreaterThanEqualOrderByFechaHoraAsc(LocalDateTime fecha);
    
    
}
