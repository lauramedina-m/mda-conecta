package net.unirfp.mda.modelo.entidades;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "idEvento")
@Builder

@Entity
@Table(name="EVENTO")
public class Evento {
	@Id
	@Column(name="ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idEvento;
	private String titulo;
	private String descripcion;
	@Column(name="FECHA_HORA")
	private LocalDateTime fechaHora;
	private String ubicacion;
	
	@OneToMany
	@JoinColumn(name="CREADO_POR")
	private Usuario creadoPor;
	
	@OneToMany
	@JoinColumn(name="ID_MINISTERIO")
	private Ministerio ministerio;
	
}
