package net.unirfp.mda.modelo.restcontroller;   // el mismo paquete que tus otros controladores

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Inscripcion;
import net.unirfp.mda.modelo.service.InscripcionService;

@RestController
@RequestMapping("/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionRestController {

    private final InscripcionService inscripcionService;

    public InscripcionRestController(InscripcionService inscripcionService) {
        this.inscripcionService = inscripcionService;
    }

    // 1. GET /inscripciones
    @GetMapping
    public List<Inscripcion> todas() {
        return inscripcionService.buscarTodas();
    }

    // 2. GET /inscripciones/1
    @GetMapping("/{id}")
    public ResponseEntity<?> una(@PathVariable int id) {
        Inscripcion inscripcion = inscripcionService.buscarUno(id);
        if (inscripcion == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa inscripción");
        } else {
            return ResponseEntity.ok(inscripcion);
        }
    }

    // 3. GET /inscripciones/evento/1
    @GetMapping("/evento/{idEvento}")
    public List<Inscripcion> porEvento(@PathVariable int idEvento) {
        return inscripcionService.buscarPorEvento(idEvento);
    }

    // 4. GET /inscripciones/evento/1/total
    @GetMapping("/evento/{idEvento}/total")
    public long totalPorEvento(@PathVariable int idEvento) {
        return inscripcionService.contarPorEvento(idEvento);
    }

    // 5. GET /inscripciones/estado/PENDIENTE
    @GetMapping("/estado/{estado}")
    public List<Inscripcion> porEstado(@PathVariable String estado) {
        return inscripcionService.buscarPorEstado(estado);
    }

    // 6. POST /inscripciones + JSON → 201 o 400
    @PostMapping
    public ResponseEntity<?> inscribir(@RequestBody Inscripcion inscripcion) {
        Inscripcion guardada = inscripcionService.inscribir(inscripcion);
        if (guardada == null) {
            return ResponseEntity.badRequest().body(
                "No se ha podido inscribir: el evento o el usuario no existen, "
              + "ya está inscrito o faltan datos (nombre, primer apellido, email)");
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
        }
    }

    // 7. PUT /inscripciones/4/estado/CONFIRMADA → 200 o 404
    @PutMapping("/{id}/estado/{estado}")
    public ResponseEntity<?> cambiarEstado(@PathVariable int id, @PathVariable String estado) {
        Inscripcion inscripcion = inscripcionService.cambiarEstado(id, estado);
        if (inscripcion == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa inscripción");
        } else {
            return ResponseEntity.ok(inscripcion);
        }
    }

    // 8. DELETE /inscripciones/5 → 200 o 404
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelar(@PathVariable int id) {
        if (inscripcionService.deleteOne(id)) {
            return ResponseEntity.ok("Inscripción cancelada");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa inscripción");
        }
    }
}