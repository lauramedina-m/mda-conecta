package net.unirfp.mda.modelo.dto;

import java.time.LocalDateTime;

import net.unirfp.mda.modelo.entidades.Material;

public record MaterialDto(Integer idMaterial, String titulo, String descripcion, LocalDateTime fechaSubida,
		Integer idMinisterio, String nombreMinisterio, Integer idUsuario, String nombreUsuario, String nombreArchivo,
		String urlDescarga) {

	public static MaterialDto convertir(Material material) {
		Integer idMinisterio = null;
		String nombreMinisterio = null;
		if (material.getMinisterio() != null) {
			idMinisterio = material.getMinisterio().getIdMinisterio();
			nombreMinisterio = material.getMinisterio().getNombre();
		}

		Integer idUsuario = null;
		String nombreUsuario = null;
		if (material.getSubidoPor() != null) {
			idUsuario = material.getSubidoPor().getIdUsuario();
			nombreUsuario = material.getSubidoPor().getNombre() + " " + material.getSubidoPor().getPrimerApellido();
		}

		String extension = "";
		if (material.getRutaArchivoUrl() != null) {
			int punto = material.getRutaArchivoUrl().lastIndexOf('.');
			if (punto >= 0) {
				extension = material.getRutaArchivoUrl().substring(punto);
			}
		}
		String tituloSeguro = material.getTitulo().replaceAll("[^A-Za-z0-9._-]", "_");
		String nombreArchivo = tituloSeguro + extension;

		return new MaterialDto(material.getIdMaterial(), material.getTitulo(), material.getDescripcion(),
				material.getFechaSubida(), idMinisterio, nombreMinisterio, idUsuario, nombreUsuario, nombreArchivo,
				"/materiales/" + material.getIdMaterial() + "/descargar");
	}
}
