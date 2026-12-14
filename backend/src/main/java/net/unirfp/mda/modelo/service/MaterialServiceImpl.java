package net.unirfp.mda.modelo.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import net.unirfp.mda.modelo.entidades.Material;
import net.unirfp.mda.modelo.entidades.Ministerio;
import net.unirfp.mda.modelo.entidades.Usuario;
import net.unirfp.mda.modelo.repository.MaterialRepository;
import net.unirfp.mda.modelo.repository.MinisterioRepository;
import net.unirfp.mda.modelo.repository.UsuarioRepository;
@Service
public class MaterialServiceImpl implements MaterialService{
	private final MaterialRepository materialRepository;
    private final MinisterioRepository ministerioRepository;
    private final UsuarioRepository usuarioRepository;

    @Value("${mda.upload-dir:uploads}")
    private String uploadDir;

    public MaterialServiceImpl(MaterialRepository materialRepository,
            MinisterioRepository ministerioRepository,
            UsuarioRepository usuarioRepository) {
        this.materialRepository = materialRepository;
        this.ministerioRepository = ministerioRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Material> listar(Integer idMinisterio) {
        if (idMinisterio == null) {
            return materialRepository.findAllByOrderByFechaSubidaDesc();
        }
        return materialRepository.findByMinisterio_IdMinisterioOrderByFechaSubidaDesc(idMinisterio);
    }

    @Override
    public Material buscarUno(Integer idMaterial) {
        return materialRepository.findById(idMaterial).orElse(null);
    }

    @Override
    public Material subir(String titulo, String descripcion, Integer idMinisterio,
            Integer idUsuario, MultipartFile archivo) throws IOException {
        if (titulo == null || titulo.isBlank() || titulo.trim().length() > 60) {
            throw new IllegalArgumentException("El título es obligatorio y admite hasta 60 caracteres");
        }
        if (descripcion != null && descripcion.length() > 200) {
            throw new IllegalArgumentException("La descripción admite hasta 200 caracteres");
        }
        if (idMinisterio == null || idUsuario == null || archivo == null || archivo.isEmpty()) {
            throw new IllegalArgumentException("Selecciona ministerio, usuario y archivo");
        }

        Ministerio ministerio = ministerioRepository.findById(idMinisterio).orElse(null);
        Usuario usuario = usuarioRepository.findById(idUsuario).orElse(null);
        if (ministerio == null || usuario == null) {
            throw new IllegalArgumentException("El ministerio o el usuario no existe");
        }

        String nombreOriginal = archivo.getOriginalFilename() == null
                ? "archivo" : archivo.getOriginalFilename().replace('\\', '/');
        String extension = "";
        int punto = nombreOriginal.lastIndexOf('.');
        if (punto >= 0 && nombreOriginal.length() - punto <= 16) {
            extension = nombreOriginal.substring(punto).replaceAll("[^A-Za-z0-9.]", "").toLowerCase();
        }
        String nombreGuardado = UUID.randomUUID() + extension;
        Path carpeta = carpetaSubidas();
        Files.createDirectories(carpeta);
        Path destino = carpeta.resolve(nombreGuardado).normalize();
        if (!destino.startsWith(carpeta)) {
            throw new IllegalArgumentException("Nombre de archivo no válido");
        }

        Files.copy(archivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);
        try {
            Material material = new Material();
            material.setTitulo(titulo.trim());
            material.setDescripcion(descripcion == null || descripcion.isBlank() ? null : descripcion.trim());
            material.setRutaArchivoUrl(nombreGuardado);
            material.setMinisterio(ministerio);
            material.setSubidoPor(usuario);
            return materialRepository.save(material);
        } catch (RuntimeException ex) {
            Files.deleteIfExists(destino);
            throw ex;
        }
    }

    @Override
    public Path rutaArchivo(Integer idMaterial) throws IOException {
        Material material = materialRepository.findById(idMaterial).orElse(null);
        if (material == null || material.getRutaArchivoUrl() == null) {
            throw new IllegalArgumentException("No existe el documento");
        }
        Path carpeta = carpetaSubidas();
        Path archivo = carpeta.resolve(material.getRutaArchivoUrl()).normalize();
        if (!archivo.startsWith(carpeta) || !Files.exists(archivo)) {
            throw new IllegalArgumentException("El archivo no está disponible en el servidor");
        }
        return archivo;
    }

    @Override
    public String nombreArchivoDescarga(Material material) {
        String extension = "";
        if (material.getRutaArchivoUrl() != null) {
            int punto = material.getRutaArchivoUrl().lastIndexOf('.');
            if (punto >= 0) {
                extension = material.getRutaArchivoUrl().substring(punto);
            }
        }
        String tituloSeguro = material.getTitulo().replaceAll("[^A-Za-z0-9._-]", "_");
        return tituloSeguro + extension;
    }

    @Override
    public boolean eliminar(Integer idMaterial) throws IOException {
        Material material = materialRepository.findById(idMaterial).orElse(null);
        if (material == null) {
            return false;
        }
        if (material.getRutaArchivoUrl() != null) {
            Path archivo = carpetaSubidas().resolve(material.getRutaArchivoUrl()).normalize();
            if (archivo.startsWith(carpetaSubidas())) {
                Files.deleteIfExists(archivo);
            }
        }
        materialRepository.delete(material);
        return true;
    }

    private Path carpetaSubidas() {
        return Paths.get(uploadDir).toAbsolutePath().normalize();
    }
}

