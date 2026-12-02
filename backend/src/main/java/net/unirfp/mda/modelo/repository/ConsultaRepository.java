package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Integer>{
	
	//List<Consulta> findByConsultaAtendidaFalse();
	//long countConsultaAtendida(boolean atendida);
	
	
	
	
	
}
