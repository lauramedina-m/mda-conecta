package net.unirfp.mda.modelo.service;

import java.time.LocalDateTime;
import java.util.List;

import net.unirfp.mda.modelo.entidades.Evento;

public interface EventoService {
	
	List<Evento> buscarTodos();
    Evento buscarUno(int idEvento);
    List<Evento> buscarProximos();
    List<Evento> buscarPorMinisterio(int idMinisterio);
    List<Evento> buscarSinInscripciones();

    Evento insertOne(Evento evento);
    Evento updateOne(Evento evento);
    boolean deleteOne(int idEvento);
}
