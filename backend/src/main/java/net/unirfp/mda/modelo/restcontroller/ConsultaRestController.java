package net.unirfp.mda.modelo.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.entidades.Consulta;
import net.unirfp.mda.modelo.service.ConsultaService;

@RestController
@RequestMapping("/consultas")
@CrossOrigin(origins = "*")
public class ConsultaRestController {
	
	private ConsultaService consultaService;
	
	public ConsultaRestController(ConsultaService consultaService) {
		this.consultaService = consultaService;
	}
	
	@GetMapping
    public List<Consulta> todas() {
        return consultaService.buscarTodas();
    }

    // buscar uno
    @GetMapping("/{id}")
    public ResponseEntity<?> una(@PathVariable int id) {
        Consulta consulta = consultaService.buscarUno(id);
        if (consulta == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa consulta");
        return ResponseEntity.ok(consulta);
    }
	//pendientes
    @GetMapping("/pendientes")
    public List<Consulta> pendientes() {
        return consultaService.buscarPendientes();
    }
    //contar pendientes
    @GetMapping("/pendientes/total")
    public Long totalPendientes()  {
    	return consultaService.contarPendientes();
    }
    
 // 5. POST /consultas + JSON
    @PostMapping
    public ResponseEntity<?> alta(@RequestBody Consulta consulta) {
        consulta.setIdConsulta(null);                              
        Consulta guardada = consultaService.insertOne(consulta);   
        if (guardada != null)                                      
            return new ResponseEntity<Consulta>(guardada, HttpStatus.valueOf(201));
        else
            return new ResponseEntity<String>("No se ha podido dar de alta", HttpStatus.valueOf(400));
    }
    
    
    @PutMapping("/{id}/atendida")                                
    public ResponseEntity<?> atender(@PathVariable int id){
    	Consulta consulta = consultaService.marcarAtendida(id);
    	if (consulta == null) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe esa consulta");
    	}
    		return ResponseEntity.ok(consulta);
  
    }
    
    
    
    
    
}
