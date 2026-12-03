package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Pertenencia;
import net.unirfp.mda.modelo.repository.PertenenciaRepository;

public class PertenenciaServiceImpl implements PertenenciaService{
	
	private PertenenciaRepository pertenenciaRepo;
	
	public PertenenciaServiceImpl(PertenenciaRepository pertenenciaRepo) {
		this.pertenenciaRepo = pertenenciaRepo;
	}
	
	@Override
	public List<Pertenencia> buscarPorIdMinisterio(int idMinisterio) {
		return pertenenciaRepo.findByMinisterio_IdMinisterio(idMinisterio);
	}

	@Override
	public List<Pertenencia> buscarPorIdUsuario(int idUsuario) {
		return pertenenciaRepo.findByUsuario_IdUsuario(idUsuario);
	}

	@Override
	public boolean buscarSiExistePorUsuarioyMinisterio(int idUsuario, int idMinisterio) {
		return pertenenciaRepo.existsByUsuario_IdUsuarioAndMinisterio_IdMinisterio(idUsuario, idMinisterio);
	}

}
