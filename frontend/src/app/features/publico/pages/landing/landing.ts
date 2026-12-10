import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-landing',
  styleUrl: './landing.css',
  templateUrl: './landing.html',
})
export class Landing {
  horarios = [
    { titulo: 'Domingo en casa', cuando: 'Domingo · 11:00', descripcion: 'Reunión general para toda la familia.' },
    { titulo: 'Reunión general', cuando: 'Martes y viernes · 19:30', descripcion: 'Reunión general para todos.' },
    { titulo: 'Jóvenes', cuando: 'Sábado · 19:30', descripcion: 'Encuentro del ministerio de jóvenes.' },
    
  ];
}
