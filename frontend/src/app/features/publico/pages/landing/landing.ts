import { Component,inject, signal } from '@angular/core';
import { DatePipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Evento } from '../../../../core/models/evento';
import { EventoService } from '../../../../core/services/evento-service';     

@Component({
  imports: [RouterLink, DatePipe],
  selector: 'app-landing',
  styleUrl: './landing.css',
  templateUrl: './landing.html',
})
export class Landing {
  private eventoService = inject(EventoService);
  protected eventos = signal<Evento[]>([]);

  horarios = [
    { titulo: 'Domingo en casa', cuando: 'Domingo · 11:00', descripcion: 'Reunión general para toda la familia.' },
    { titulo: 'Reunión general', cuando: 'Martes y viernes · 19:30', descripcion: 'Reunión general para todos.' },
    { titulo: 'Jóvenes', cuando: 'Sábado · 19:30', descripcion: 'Encuentro del ministerio de jóvenes.' },
    
  ];

  constructor() {
    this.eventoService.listarProximos().subscribe((lista) => {
      this.eventos.set(lista.slice(0, 3));
    });
  }
}
