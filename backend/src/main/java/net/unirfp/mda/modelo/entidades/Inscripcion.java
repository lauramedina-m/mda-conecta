package net.unirfp.mda.modelo.entidades;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "idInscripcion")
@Builder

@Entity
@Table(name="INSCRIPCION")
public class Inscripcion {
	@Id
	@Column(name="ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idInscripcion;           	 // INT UNSIGNED AUTO_INCREMENT PRIMARY KEY
	private String nombre;                    	// VARCHAR (50) NOT NULL
	@Column(name="PRIMER_APELLIDO")
	private String primerApellido;            	 //VARCHAR (60) NOT NULL
	@Column(name="SEGUNDO_APELLIDO")
	private String segundoApellido;             // VARCHAR (60),
	private String email;                       // VARCHAR (120) NOT NULL
	@CreationTimestamp
	@Column(name="FECHA_INSCRIPCION")
	private LocalDateTime fechaInscripcion;     //TIMESTAMP DEFAULT CURRENT_TIMESTAMP
	@Builder.Default								 //builder.default para que lombok respete el valor por defecto
	private String estado = "CONFIRMADA"; 						//VARCHAR (20) DEFAULT 'CONFIRMADA'
	
	@ManyToOne
	@JoinColumn(name="USUARIO_ID")
	private Usuario usuario;
	
	@ManyToOne
	@JoinColumn(name="EVENTO_ID")
	private Evento evento;
	
}
