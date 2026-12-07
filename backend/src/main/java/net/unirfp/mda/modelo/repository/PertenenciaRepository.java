package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Pertenencia;

public interface PertenenciaRepository extends JpaRepository<Pertenencia, Integer>{
	List<Pertenencia> findByMinisterio_IdMinisterio(int idMinisterio);
    List<Pertenencia> findByUsuario_IdUsuario(int idUsuario);
    boolean existsByUsuario_IdUsuarioAndMinisterio_IdMinisterio(int idUsuario, int idMinisterio);
    Pertenencia findByUsuario_IdUsuarioAndMinisterio_IdMinisterio(int idUsuario, int idMinisterio);
}
