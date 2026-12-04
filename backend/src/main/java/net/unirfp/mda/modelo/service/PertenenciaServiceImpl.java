package net.unirfp.mda.modelo.service;

import java.util.List;

import net.unirfp.mda.modelo.entidades.Pertenencia;
import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.PertenenciaRepository;
import net.unirfp.mda.modelo.repository.UsuarioRepository;

public class PertenenciaServiceImpl implements PertenenciaService{
	
	private PertenenciaRepository pertenenciaRepo;
	private UsuarioRepository usuRepo;
	//private MinisterioRepository minisRepo; PENDIENTE HACER REPOSITORY
	
	public PertenenciaServiceImpl(PertenenciaRepository pertenenciaRepo, UsuarioRepository usuRepo) {
		this.pertenenciaRepo = pertenenciaRepo;
		this.usuRepo = usuRepo;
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
	public List<Pertenencia> listarTodas() {
		return pertenenciaRepo.findAll();
	}

	@Override
	public Pertenencia asignar(int idUsuario, int idMinisterio) {
		Usuario usuario = usuRepo.findById(idUsuario).orElse(null);
		//Ministerio ministerio = 
		return null;
	}

	@Override
	public boolean eliminar(int id) {
		if(!pertenenciaRepo.existsById(id)) {
			return false;
		}
		pertenenciaRepo.deleteById(id);
		return true;
	}

}
