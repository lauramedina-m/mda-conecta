package net.unirfp.mda.modelo.service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import net.unirfp.mda.modelo.entidades.Material;

public interface MaterialService {
	List<Material> listar(Integer idMinisterio);
    Material buscarUno(Integer idMaterial);
    Material subir(String titulo, String descripcion, Integer idMinisterio,
            Integer idUsuario, MultipartFile archivo) throws IOException;
    Path rutaArchivo(Integer idMaterial) throws IOException;
    String nombreArchivoDescarga(Material material);
    boolean eliminar(Integer idMaterial) throws IOException;
}
