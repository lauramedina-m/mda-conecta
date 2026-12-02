package net.unirfp.mda.modelo.entidades;

import java.time.LocalDate;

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
@EqualsAndHashCode(of = "idMaterial")
@Builder

@Entity
@Table(name="MATERIAL")
public class Material {
	@Id
	@Column(name="ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idMaterial;
	private String titulo;
	private String descripcion;
	@Column(name="RUTA_ARCHIVO_URL")
	private String rutaArchivoUrl;
	@Column(name="FECHA_SUBIDA")
	private LocalDate fechaSubida; //FALTA TIMESTAMP
	
	@ManyToOne
	@JoinColumn(name = "SUBIDO_POR_ID")
	private Usuario subidoPor;
}
