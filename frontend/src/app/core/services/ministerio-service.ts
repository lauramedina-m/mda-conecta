import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Ministerio } from '../models/ministerio';
import { Pertenencia } from '../models/pertenencia';

@Service()
export class MinisterioService {
  private http = inject(HttpClient);
  private url = `${environment.apiUrl}/ministerios`;
  private urlPertenencias = `${environment.apiUrl}/pertenencias`;

  // GET /ministerios/
  listar(): Observable<Ministerio[]> {
    return this.http.get<Ministerio[]>(`${this.url}/`);
  }

  // POST /ministerios/
  crear(nombre: string): Observable<Ministerio> {
    return this.http.post<Ministerio>(`${this.url}/`, { nombre });
  }

  // DELETE /ministerios/{id}   (responde con texto)
  eliminar(id: number): Observable<string> {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }

  // ----- Pertenencias (miembros de cada ministerio) -----

  // GET /pertenencias/ministerio/{idMinisterio}
  miembros(ministerioId: number): Observable<Pertenencia[]> {
    return this.http.get<Pertenencia[]>(`${this.urlPertenencias}/ministerio/${ministerioId}`);
  }

  // POST /pertenencias/asignar/{idUsuario}/{idMinisterio}   (sin cuerpo)
  darDeAlta(usuarioId: number, ministerioId: number): Observable<Pertenencia> {
    return this.http.post<Pertenencia>(`${this.urlPertenencias}/asignar/${usuarioId}/${ministerioId}`, null);
  }

  // DELETE /pertenencias/baja/{idUsuario}/{idMinisterio}   (responde con texto)
  darDeBaja(usuarioId: number, ministerioId: number): Observable<string> {
    return this.http.delete(`${this.urlPertenencias}/baja/${usuarioId}/${ministerioId}`, {
      responseType: 'text',
    });
  }
}