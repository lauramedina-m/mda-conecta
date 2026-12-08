package net.unirfp.mda.modelo.dto;

import net.unirfp.mda.modelo.entidades.Usuario;

public record UsuarioDto(
		Integer idUsuario,
        String nombre,
        String primerApellido,
        String segundoApellido,
        String email,
        String nombreRol) {
	
	public static UsuarioDto convertA(Usuario usuario) {
        String rol = null;
        if (usuario.getRol() != null) {
            rol = usuario.getRol().getNombre();
        }

        return new UsuarioDto(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getPrimerApellido(),
                usuario.getSegundoApellido(),
                usuario.getEmail(),
                rol);
    }
}
