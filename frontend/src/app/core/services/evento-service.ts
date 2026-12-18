import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Evento } from '../models/evento';

@Service()
export class EventoService {
  private http = inject(HttpClient);
  private url = `${environment.apiUrl}/eventos`;

  // GET /eventos/proximos
  listarProximos(): Observable<Evento[]> {
    return this.http.get<Evento[]>(`${this.url}/proximos`);
  }
}