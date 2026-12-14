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
@EqualsAndHashCode(of = "idPertenencia")
@Builder

@Entity
@Table(name="PERTENENCIA")
public class Pertenencia {
	@Id
	@Column(name="ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private  Integer idPertenencia;
	
	@CreationTimestamp
	@Column(name = "FECHA_ALTA") 
	private LocalDateTime fechaAlta;
	
	@ManyToOne
	@JoinColumn(name="USUARIO_ID")
	private Usuario usuario;
	
	@ManyToOne
	@JoinColumn(name="MINISTERIO_ID")
	private Ministerio ministerio;
	
	@Builder.Default
    @Column(name = "ES_LIDER")
    private Boolean esLider = false;
}
