package net.unirfp.mda.modelo.dto;

import net.unirfp.mda.modelo.entidades.Pertenencia;

public record PertenenciaDto(
		Integer idPertenencia,
        Integer idUsuario,
        String nombreCompletoUsuario,
        String emailUsuario,
        Integer idMinisterio,
        String nombreMinisterio) {
	public static PertenenciaDto convertA(Pertenencia pertenencia) {
        Integer idUser = null;
        String nombreCompleto = null;
        String email = null;

        if (pertenencia.getUsuario() != null) {
            idUser = pertenencia.getUsuario().getIdUsuario();
            nombreCompleto = pertenencia.getUsuario().getNombre() + " "
                           + pertenencia.getUsuario().getPrimerApellido();
            email = pertenencia.getUsuario().getEmail();
        }

        Integer idMin = null;
        String nomMin = null;

        if (pertenencia.getMinisterio() != null) {
            idMin = pertenencia.getMinisterio().getIdMinisterio();
            nomMin = pertenencia.getMinisterio().getNombre();
        }

        return new PertenenciaDto(
                pertenencia.getIdPertenencia(),
                idUser,
                nombreCompleto,
                email,
                idMin,
                nomMin);
    }
}
