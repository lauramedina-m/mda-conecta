package net.unirfp.mda.modelo.dto;

import java.time.LocalDateTime;

import net.unirfp.mda.modelo.entidades.Evento;

public record EventoDto(
        Integer idEvento,
        String titulo,
        String descripcion,
        LocalDateTime fechaHora,
        String ubicacion,
        Integer idMinisterio,
        String nombreMinisterio,
        String creadoPor) {          // solo "nombre y apellido", sin password ni email

    // (ficha completa) a EventoDto (tarjeta resumen)
    public static EventoDto convertA(Evento evento) {

       
        String nombreCreador = null;
        if (evento.getCreadoPor() != null) {
            nombreCreador = evento.getCreadoPor().getNombre() + " "
                          + evento.getCreadoPor().getPrimerApellido();
        }

        return new EventoDto(
                evento.getIdEvento(),
                evento.getTitulo(),
                evento.getDescripcion(),
                evento.getFechaHora(),
                evento.getUbicacion(),
                evento.getMinisterio().getIdMinisterio(),     
                evento.getMinisterio().getNombre(),
                nombreCreador);
    }
}