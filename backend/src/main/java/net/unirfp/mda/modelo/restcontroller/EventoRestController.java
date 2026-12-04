package net.unirfp.mda.modelo.restcontroller;   

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import net.unirfp.mda.modelo.entidades.Evento;
import net.unirfp.mda.modelo.service.EventoService;

@RestController
@RequestMapping("/eventos")
@CrossOrigin(origins = "*")
public class EventoRestController {

    private final EventoService eventoService;

    public EventoRestController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    // 1. GET /eventos → todos, ordenados por fecha
    @GetMapping
    public List<Evento> todos() {
        return eventoService.buscarTodos();
    }

    // 3. GET /eventos/proximos → desde ahora en adelante
    @GetMapping("/proximos")
    public List<Evento> proximos() {
        return eventoService.buscarProximos();
    }

    // 5. GET /eventos/sin-inscripciones
    @GetMapping("/sin-inscripciones")
    public List<Evento> sinInscripciones() {
        return eventoService.buscarSinInscripciones();
    }

    // 4. GET /eventos/ministerio/3
    @GetMapping("/ministerio/{idMinisterio}")
    public List<Evento> porMinisterio(@PathVariable int idMinisterio) {
        return eventoService.buscarPorMinisterio(idMinisterio);
    }

    // 2. GET /eventos/1 → 200 o 404
    @GetMapping("/{id}")
    public ResponseEntity<?> uno(@PathVariable int id) {
        Evento evento = eventoService.buscarUno(id);
        if (evento == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese evento");
        } else {
            return ResponseEntity.ok(evento);
        }
    }

    // 6. POST /eventos + JSON → 201 o 400
    @PostMapping
    public ResponseEntity<?> alta(@RequestBody Evento evento) {
        evento.setIdEvento(null);                                  // forzar INSERT
        Evento guardado = eventoService.insertOne(evento);
        if (guardado == null) {
            return ResponseEntity.badRequest().body("No se ha podido crear el evento");
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
        }
    }

    // 7. PUT /eventos + JSON completo CON idEvento → 200 o 404
    @PutMapping
    public ResponseEntity<?> modificar(@RequestBody Evento evento) {
        Evento modificado = eventoService.updateOne(evento);
        if (modificado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese evento");
        } else {
            return ResponseEntity.ok(modificado);
        }
    }

    // 8. DELETE /eventos/5 → 200 o 409
    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable int id) {
        if (eventoService.deleteOne(id)) {
            return ResponseEntity.ok("Evento eliminado");
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("No se ha podido borrar: no existe o tiene inscripciones");
        }
    }
}