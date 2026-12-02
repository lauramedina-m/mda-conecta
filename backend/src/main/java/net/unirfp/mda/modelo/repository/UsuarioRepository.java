package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import net.unirfp.mda.modelo.entidades.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
	Usuario findByEmail(String email);
	List<Usuario>findByRolNombre(String rol);
	List<Usuario>findByPrimerApellidoContainingIgnoreCase(String txt);
	boolean existsByEmail(String email);
}
