package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Pertenencia;
import net.unirfp.mda.modelo.repository.PertenenciaRepository;

@RestController
@RequestMapping("/pertenencia")
@CrossOrigin(origins = "*")
public class PertenenciaRestController {
	private PertenenciaRepository pertenenciaRepo;
	
	public PertenenciaRestController(PertenenciaRepository pertenenciaRepo) {
		this.pertenenciaRepo=pertenenciaRepo;
	}
	
	@GetMapping("/idMinisterio/{idMinisterio}")
	public List<Pertenencia>buscarPorIdMinisterio(@PathVariable int idMinisterio) {
		return pertenenciaRepo.findByMinisterio_IdMinisterio(idMinisterio);
	}   //FALTA CONTROLAR SI NO EXISTE
	
	@GetMapping("/idUsuario/{idUsuario}")
	public List<Pertenencia>buscarPorIdUsuario(@PathVariable int idUsuario) {
		return pertenenciaRepo.findByUsuario_IdUsuario(idUsuario);    //FALTA CONTROLAR SI NO EXISTE
	}
	
	@GetMapping("/existe/{idUsuario}/{idMinisterio}")
	public boolean buscarSiExistePorUsuarioyMinisterio(@PathVariable int idUsuario, @PathVariable int idMinisterio) {
		return pertenenciaRepo.existsByUsuario_IdUsuarioAndMinisterio_IdMinisterio(idUsuario, idMinisterio);
	}

}
