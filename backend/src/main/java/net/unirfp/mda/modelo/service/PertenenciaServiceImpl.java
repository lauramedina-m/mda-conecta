package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Ministerio;
import net.unirfp.mda.modelo.entidades.Pertenencia;
import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.MinisterioRepository;
import net.unirfp.mda.modelo.repository.PertenenciaRepository;
import net.unirfp.mda.modelo.repository.UsuarioRepository;
@Service
public class PertenenciaServiceImpl implements PertenenciaService{
	
	private PertenenciaRepository pertenenciaRepo;
	private UsuarioRepository usuRepo;
	private MinisterioRepository minisRepo;
	
	public PertenenciaServiceImpl(PertenenciaRepository pertenenciaRepo, UsuarioRepository usuRepo, MinisterioRepository minisRepo) {
		this.pertenenciaRepo = pertenenciaRepo;
		this.usuRepo = usuRepo;
		this.minisRepo = minisRepo;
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
		Ministerio ministerio = minisRepo.findById(idMinisterio).orElse(null);
		
		if (usuario == null || ministerio == null) {
            return null;
        }
        if (pertenenciaRepo.existsByUsuario_IdUsuarioAndMinisterio_IdMinisterio(idUsuario, idMinisterio)) {
            return null;
        }

        Pertenencia nueva = new Pertenencia();
        nueva.setUsuario(usuario);
        nueva.setMinisterio(ministerio);
        return pertenenciaRepo.save(nueva);
	}


	@Override
	public boolean eliminarPorUsuarioYMinisterio(int idUsuario, int idMinisterio) {
		Pertenencia pertenencia = pertenenciaRepo.findByUsuario_IdUsuarioAndMinisterio_IdMinisterio(idUsuario, idMinisterio);
		if(pertenencia == null) {
			return false;
		}
		pertenenciaRepo.delete(pertenencia);
		return true;
	}

}
