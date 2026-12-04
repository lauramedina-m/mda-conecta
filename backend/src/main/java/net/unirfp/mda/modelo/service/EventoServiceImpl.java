package net.unirfp.mda.modelo.service;

import java.time.LocalDateTime;
import java.util.List;

import net.unirfp.mda.modelo.repository.EventoRepository;
import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Evento;

@Service
public class EventoServiceImpl implements EventoService{


	private final EventoRepository eventoRepository;

	public EventoServiceImpl(EventoRepository eventoRepository) {
		this.eventoRepository = eventoRepository;

	}

	@Override
	public List<Evento> buscarTodos() {
		
		return eventoRepository.findAllByOrderByFechaHoraAsc();
	}

	@Override
	public Evento buscarUno(int idEvento) {
		
		return eventoRepository.findById(idEvento).orElse(null);
	}

	@Override
	public List<Evento> buscarProximos() {
		
		return eventoRepository.findByFechaHoraGreaterThanEqualOrderByFechaHoraAsc(LocalDateTime.now());
	}

	@Override
	public List<Evento> buscarPorMinisterio(int idMinisterio) {
	
		return eventoRepository.findByMinisterio_IdMinisterio(idMinisterio);
	}

	@Override
	public List<Evento> buscarSinInscripciones() {		// TODO Auto-generated method stub
		return eventoRepository.buscarSinInscripciones();
	}

	@Override
	public Evento insertOne(Evento evento) {

		try {
			evento.setIdEvento(null);
			return eventoRepository.save(evento);
		}catch(Exception e) {
			System.out.println("Imposible insertar Evento : " + e.getMessage());
			return null;
		}
		
	}

	@Override
	public Evento updateOne(Evento evento) {
	    if (evento.getIdEvento() == null || !eventoRepository.existsById(evento.getIdEvento())) {
	    	return null;
	    }else {
	    	return eventoRepository.save(evento);
	    }
	}

	//quebradero
	@Override
	public boolean deleteOne(int idEvento) {
	    if (!eventoRepository.existsById(idEvento))
	        return false;                        // no existe
	    try {
	        eventoRepository.deleteById(idEvento);
	        return true;                         // borrado
	    } catch (Exception e) {
	        System.out.println("No se puede borrar el evento: " + e.getMessage());
	        return false;    // tiene inscripciones (FK lo impide)
	    }
	}



}
