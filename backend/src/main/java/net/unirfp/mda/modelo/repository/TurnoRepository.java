package net.unirfp.mda.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.unirfp.mda.modelo.entidades.Turno;

public interface TurnoRepository extends JpaRepository<Turno, Integer> {

    List<Turno> findAllByOrderByFechaHoraAsc();

    List<Turno> findByMinisterio_IdMinisterioOrderByFechaHoraAsc(Integer idMinisterio);

    List<Turno> findByUsuario_IdUsuarioOrderByFechaHoraAsc(Integer idUsuario);

    List<Turno> findByMinisterio_IdMinisterioAndUsuario_IdUsuarioOrderByFechaHoraAsc(
            Integer idMinisterio, Integer idUsuario);
}
