package net.unirfp.mda.modelo.restcontroller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import net.unirfp.mda.modelo.dto.MaterialDto;
import net.unirfp.mda.modelo.entidades.Material;
import net.unirfp.mda.modelo.service.MaterialService;

@RestController
@RequestMapping("/materiales")
@CrossOrigin(origins = "*")
public class MaterialRestController {

	private final MaterialService materialService;

	public MaterialRestController(MaterialService materialService) {
		this.materialService = materialService;
	}

	// GET /api/materiales?ministerioId=2
	@GetMapping
	public List<MaterialDto> listar(@RequestParam(required = false) Integer ministerioId) {
		return materialService.listar(ministerioId).stream().map(MaterialDto::convertir).toList();
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> uno(@PathVariable Integer id) {
		Material material = materialService.buscarUno(id);
		if (material == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese documento");
		}
		return ResponseEntity.ok(MaterialDto.convertir(material));
	}

	// Multipart: titulo, descripcion (opcional), ministerioId, usuarioId y archivo.
	@PostMapping(value = "/subir", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> subir(@RequestParam String titulo, @RequestParam(required = false) String descripcion,
			@RequestParam Integer ministerioId, @RequestParam Integer usuarioId,
			@RequestParam("archivo") MultipartFile archivo) {
		try {
			Material creado = materialService.subir(titulo, descripcion, ministerioId, usuarioId, archivo);
			return ResponseEntity.status(HttpStatus.CREATED).body(MaterialDto.convertir(creado));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		} catch (IOException ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("No se ha podido guardar el archivo");
		}
	}

	@GetMapping("/{id}/descargar")
	public ResponseEntity<?> descargar(@PathVariable Integer id) {
		try {
			Material material = materialService.buscarUno(id);
			if (material == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese documento");
			}
			Path path = materialService.rutaArchivo(id);
			Resource recurso = new UrlResource(path.toUri());
			String nombre = materialService.nombreArchivoDescarga(material);
			return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM)
					.header(HttpHeaders.CONTENT_DISPOSITION,
							ContentDisposition.attachment().filename(nombre, StandardCharsets.UTF_8).build().toString())
					.body(recurso);
		} catch (IOException | IllegalArgumentException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminar(@PathVariable Integer id) {
		try {
			if (!materialService.eliminar(id)) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese documento");
			}
			return ResponseEntity.ok("Documento eliminado correctamente");
		} catch (IOException ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("No se ha podido eliminar el archivo");
		}
	}
}
