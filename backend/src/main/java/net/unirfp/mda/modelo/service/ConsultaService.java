package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Consulta;

public interface ConsultaService {
	
	List<Consulta> buscarTodas();
	Consulta buscarUno(int idConsulta);
	
	List<Consulta> buscarPendientes();
	long contarPendientes();
	
	Consulta insertOne (Consulta consulta);
	Consulta marcarAtendida(int idConsulta);
	
}
