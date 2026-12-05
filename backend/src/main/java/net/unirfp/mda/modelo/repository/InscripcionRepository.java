package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Integer> {

	/*
	 * 
	 * -- 10. Mostrar todos los inscritos en cada evento. SELECT e.titulo AS evento,
	 * i.nombre, i.primer_apellido, i.email, i.estado, i.fecha_inscripcion FROM
	 * inscripcion i INNER JOIN evento e ON i.evento_id = e.id ORDER BY e.titulo;
	 * 
	 * -- 11. Contar cuántas personas están inscritas en cada evento. SELECT
	 * e.titulo AS evento, COUNT(i.id) AS total_inscritos FROM evento e LEFT JOIN
	 * inscripcion i ON e.id = i.evento_id GROUP BY e.id, e.titulo;
	 * 
	 * -- 12. Mostrar las inscripciones pendientes. SELECT nombre, primer_apellido,
	 * email, estado FROM inscripcion WHERE estado = 'PENDIENTE';
	 */

	// SQL 10
	List<Inscripcion> findByEvento_IdEventoOrderByFechaInscripcionAsc(Integer idEvento);

	// SQL 11
	long countByEvento_IdEvento(Integer idEvento);

	// SQL 12
	List<Inscripcion> findByEstado(String estado);

	// USUARIO (registrados)
	boolean existsByUsuario_IdUsuarioAndEvento_IdEvento(Integer idUsuario, Integer idEvento);

	// EMAIL inscrito en este evento? (visitantes sin cuenta)
	boolean existsByEmailAndEvento_IdEvento(String email, Integer idEvento);
}