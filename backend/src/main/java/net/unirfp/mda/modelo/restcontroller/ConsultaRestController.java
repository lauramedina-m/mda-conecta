package net.unirfp.mda.modelo.restcontroller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.unirfp.mda.modelo.service.ConsultaService;

@RestController
@RequestMapping("/consultas")
@CrossOrigin(origins = "*")
public class ConsultaRestController {
	
	private ConsultaService consultaService;
	
	public ConsultaRestController(ConsultaService consultaService) {
		this.consultaService = consultaService;
	}
	
	//@PostMapping("/")
	//public ResponseEntity<?> 
	
	
}
