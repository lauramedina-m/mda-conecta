import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Rol, Usuario } from '../models/usuario';

@Service()
export class UsuarioService {
  private http = inject(HttpClient);
  private url = `${environment.apiUrl}/usuarios`;

  // GET /usuarios/   (ojo: con la barra final, como en el @GetMapping("/"))
  listar(): Observable<Usuario[]> {
    return this.http.get<Usuario[]>(`${this.url}/`);
  }

  // GET /usuarios/{id}
  obtener(id: number): Observable<Usuario> {
    return this.http.get<Usuario>(`${this.url}/${id}`);
  }

  // PUT /usuarios/actualizar/{id}
  actualizar(id: number, datos: Partial<Usuario>): Observable<Usuario> {
    return this.http.put<Usuario>(`${this.url}/actualizar/${id}`, datos);
  }

  // PUT /usuarios/cambiarrol/{idUsuario}/{rolName}   (sin cuerpo)
  cambiarRol(id: number, nombreRol: string): Observable<Usuario> {
    return this.http.put<Usuario>(`${this.url}/cambiarrol/${id}/${nombreRol}`, null);
  }

  // DELETE /usuarios/{id}   (el back responde con un texto, no con JSON)
  eliminar(id: number): Observable<string> {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }

  // GET /rol/
  listarRoles(): Observable<Rol[]> {
    return this.http.get<Rol[]>(`${environment.apiUrl}/rol/`);
  }
}