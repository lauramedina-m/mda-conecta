package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Consulta;
import net.unirfp.mda.modelo.repository.ConsultaRepository;

@Service
public class ConsultaServiceImpl implements ConsultaService{
	
	
	private ConsultaRepository consultaRepository;
	
	public ConsultaServiceImpl(ConsultaRepository consultaRepository) {
		this.consultaRepository = consultaRepository;
	}
	
	
	
	@Override
	public List<Consulta> findByConsultaAtendidaFalse() {
		
		return null;
	}

	@Override
	public long countConsultaAtendida() {
		// TODO Auto-generated method stub
		return 0;
	}

}
