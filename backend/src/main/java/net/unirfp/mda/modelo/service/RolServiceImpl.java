package net.unirfp.mda.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import net.unirfp.mda.modelo.entidades.Rol;
import net.unirfp.mda.modelo.repository.RolRepository;
@Service
public class RolServiceImpl implements RolService{
	
	private RolRepository rolRepo;
	
	public RolServiceImpl(RolRepository rolRepo) {
		this.rolRepo=rolRepo;
	}

	@Override
	public Rol buscarPorNombre(String nombre) {
		return rolRepo.findByNombre(nombre.toUpperCase());
	}

	@Override
	public List <Rol> todos() {
		return rolRepo.findAll();
	}

	@Override
	public Rol buscarPorId(int id) {
		return rolRepo.findById(id).orElse(null);
	}

}
