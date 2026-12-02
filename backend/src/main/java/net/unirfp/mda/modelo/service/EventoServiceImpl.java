package net.unirfp.mda.modelo.service;

import java.time.LocalDateTime;
import java.util.List;

import net.unirfp.mda.modelo.repository.EventoRepository;
import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Evento;

@Service
public class EventoServiceImpl implements EventoService{

	private final EventoRepository eventoRepository;

	EventoServiceImpl(EventoRepository eventoRepository) {
		this.eventoRepository = eventoRepository;
	}

	@Override
	public List<Evento> buscarPorximosEventos(LocalDateTime ahora) {
		// TODO Auto-generated method stub
		return null;//eventoRepository.findByFechaHoraAfterOrderByFechaHoraAsc(LocalDateTime.now());
	}

}
