package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Integer>{
	
		/*
		 * -- 18. Mostrar las consultas que todavía no han sido atendidas.
	SELECT
	    nombre,
	    email,
	    asunto,
	    mensaje,
	    fecha_envio
	FROM consulta
	WHERE consulta_atendida = FALSE;
	
	-- 19. Contar las consultas atendidas y pendientes.
	SELECT
	    consulta_atendida,
	    COUNT(*) AS total
	FROM consulta
	GROUP BY consulta_atendida;
		 */

	
	List<Consulta> findByConsultaAtendidaFalseOrderByFechaEnvioDesc();
	
	long countByConsultaAtendida(boolean atendida);
	
	
	
	
	
}
