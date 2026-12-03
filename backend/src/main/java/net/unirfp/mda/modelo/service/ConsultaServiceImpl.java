package net.unirfp.mda.modelo.service;

import java.util.List;


import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Consulta;
import net.unirfp.mda.modelo.repository.ConsultaRepository;

@Service
public class ConsultaServiceImpl implements ConsultaService{
	
	

	private final ConsultaRepository consultaRepository;
	
	public ConsultaServiceImpl(ConsultaRepository consultaRepository) {
		this.consultaRepository = consultaRepository;

	}

	@Override
	public List<Consulta> buscarTodas() {
		// TODO Auto-generated method stub
		return consultaRepository.findAll();
	}

	@Override
	public Consulta buscarUno(int idConsulta) {
		// TODO Auto-generated method stub
		return consultaRepository.findById(idConsulta).orElse(null);
	}

	@Override
	public List<Consulta> buscarPendientes() {
		
		return consultaRepository.findByConsultaAtendidaFalseOrderByFechaEnvioDesc();
	}

	@Override
	public long contarPendientes() {
		
		return consultaRepository.countByConsultaAtendida(false);
	}

	@Override
	public Consulta insertOne(Consulta consulta) {
		try {
			consulta.setConsultaAtendida(false); 
			return consultaRepository.save(consulta);
		}catch(Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
	}

	
		// Busca la consulta con ese id
		// Si no existe:
	//	     devuelve null 
		// Si existe:
	//	     cámbia consultaAtendida a true
	//	     guárda 
	//	     devuélvela
	@Override
	public Consulta marcarAtendida(int idConsulta) {
		Consulta consulta = consultaRepository.findById(idConsulta).orElse(null);
		
		if (consulta == null) {
			return null;
		}
		consulta.setConsultaAtendida(true);
		return consultaRepository.save(consulta);
		
	}
	
	


}
