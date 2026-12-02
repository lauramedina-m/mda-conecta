package net.unirfp.mda.modelo.service;

import java.time.LocalDateTime;
import java.util.List;

import net.unirfp.mda.modelo.entidades.Evento;

public interface EventoService {
	
	List<Evento> buscarPorximosEventos(LocalDateTime ahora);
	
	
}
