package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import net.unirfp.mda.modelo.entidades.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
	Usuario findByEmail(String email);
	List<Usuario>findByRolNombre(String rol);
	List<Usuario>findByPrimerApellidoContainingIgnoreCase(String txt);
	boolean existsByEmail(String email);
	
	//Buscar usuarios sin ministerio asignado
	@Query("SELECT u FROM Usuario u WHERE u.rol.nombre = 'MIEMBRO' " +
		       "AND u NOT IN (SELECT p.usuario FROM Pertenencia p)")
		List<Usuario> findMiembrosSinMinisterio();
	
}
