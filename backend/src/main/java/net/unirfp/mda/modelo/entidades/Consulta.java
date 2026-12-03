package net.unirfp.mda.modelo.entidades;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "idConsulta")
@Builder

@Entity
@Table(name="CONSULTA")
public class Consulta {
	@Id
	@Column(name="ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idConsulta;						// INT UNSIGNED AUTO_INCREMENT PRIMARY KEY
	private String nombre;							 
	private String email;
	private String asunto;
	private String mensaje;
	@CreationTimestamp
	@Column(name="FECHA_ENVIO")
	private LocalDateTime fechaEnvio;           
	
	@Builder.Default								 //builder.default para que lombok respete el valor por defecto
	@Column(name="CONSULTA_ATENDIDA")
	private Boolean consultaAtendida = false;
	
}
