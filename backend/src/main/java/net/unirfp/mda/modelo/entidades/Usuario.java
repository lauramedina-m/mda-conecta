package net.unirfp.mda.modelo.entidades;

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
@EqualsAndHashCode(of = "idUsuario")
@Builder

@Entity
@Table(name="USUARIO")
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Integer idUsuario;
	private String nombre;
	@Column(name="PRIMER_APELLIDO")
	private String primerApellido;
	@Column(name="SEGUNDO_APELLIDO")
	private String segundoApellido;
	private String email;
	private String password; //HABRA QUE HACER UN RECORD PARA OCULTAR LA PASSWORD
	
	
	//Relacion uni-direccional one to many asociado a Usuario
		@ManyToOne
		@JoinColumn(name="ROL_ID")
		private Rol rol;

}
