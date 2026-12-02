package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Consulta;

public interface ConsultaService {
	
	List<Consulta> findByConsultaAtendidaFalse();
	long countConsultaAtendida();
	
	
}
