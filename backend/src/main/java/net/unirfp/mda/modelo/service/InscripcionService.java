package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Inscripcion;

public interface InscripcionService {

	List<Inscripcion> buscarTodas();

	Inscripcion buscarUno(int idInscripcion);

	List<Inscripcion> buscarPorEvento(int idEvento);

	long contarPorEvento(int idEvento);

	List<Inscripcion> buscarPorEstado(String estado);

	Inscripcion inscribir(Inscripcion inscripcion); // registrado o visitante

	Inscripcion cambiarEstado(int idInscripcion, String estado); // admin confirma una PENDIENTE

	boolean deleteOne(int idInscripcion); // cancelar inscripción

}
