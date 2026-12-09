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

  listar(): Observable<Ministerio[]> {
    return this.http.get<Ministerio[]>(this.url);
  }

  crear(nombre: string): Observable<Ministerio> {
    return this.http.post<Ministerio>(this.url, { nombre });
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }

  // ----- Pertenencias (miembros de cada ministerio) -----
  miembros(ministerioId: number): Observable<Pertenencia[]> {
    return this.http.get<Pertenencia[]>(`${this.url}/${ministerioId}/miembros`);
  }

  darDeAlta(usuarioId: number, ministerioId: number): Observable<Pertenencia> {
    return this.http.post<Pertenencia>(`${environment.apiUrl}/pertenencias`, { usuarioId, ministerioId });
  }

  darDeBaja(pertenenciaId: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiUrl}/pertenencias/${pertenenciaId}`);
  }
}