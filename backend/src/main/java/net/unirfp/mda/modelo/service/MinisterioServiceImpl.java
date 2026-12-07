package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Ministerio;
import net.unirfp.mda.modelo.repository.MinisterioRepository;
@Service
public class MinisterioServiceImpl implements MinisterioService{
	
	private MinisterioRepository minisRepo;
	
	public MinisterioServiceImpl (MinisterioRepository minisRepo) {
		this.minisRepo = minisRepo;
	}

	@Override
	public List<Ministerio> listarTodos() {
		return minisRepo.findAllByOrderByNombreAsc();
	}

	@Override
	public Ministerio buscarPorId(int id) {
		return minisRepo.findById(id).orElse(null);
	}

	@Override
	public Ministerio crear(Ministerio ministerio) {
		Ministerio existente = minisRepo.findByNombreIgnoreCase(ministerio.getNombre());
		if(existente != null) {
			return null;
		}
		return minisRepo.save(ministerio);
	}

	@Override
	public Ministerio actualizar(int id, Ministerio datosNuevos) {
		Ministerio ministerio = minisRepo.findById(id).orElse(null);
		if(ministerio == null) {
			return null;
		}
		ministerio.setNombre(datosNuevos.getNombre());
		return minisRepo.save(ministerio);
	}

	@Override
	public boolean eliminar(int id) {
		if(!minisRepo.existsById(id)) {
			return false;
		}
		minisRepo.deleteById(id); 
		return true;
	}

}
