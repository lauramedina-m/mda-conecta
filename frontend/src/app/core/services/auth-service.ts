import { Service, computed, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';
import { environment } from '../../../environments/environment';
import { LoginRequest, RegistroRequest } from '../models/auth';
import { Usuario } from '../models/usuario';

@Service()
export class AuthService {
  private http = inject(HttpClient);
  private router = inject(Router);
  private url = `${environment.apiUrl}/usuarios`;

  // Usuario con sesión iniciada (null = nadie). Se recupera del navegador al recargar.
  readonly usuario = signal<Usuario | null>(this.leerUsuarioGuardado());

  // Valores calculados: se actualizan solos cuando cambia "usuario"
  readonly estaLogueado = computed(() => this.usuario() !== null);
  readonly esAdmin = computed(() => this.usuario()?.nombreRol === 'ADMINISTRADOR');

  // POST /usuarios/login -> el back devuelve el UsuarioDto si email y contraseña son correctos
  login(datos: LoginRequest): Observable<Usuario> {
    return this.http.post<Usuario>(`${this.url}/login`, datos).pipe(
      tap((usuario) => {
        localStorage.setItem('usuario', JSON.stringify(usuario));
        this.usuario.set(usuario);
      }),
    );
  }

  // POST /usuarios/registro
  registro(datos: RegistroRequest): Observable<Usuario> {
    return this.http.post<Usuario>(`${this.url}/registro`, datos);
  }

  logout(): void {
    localStorage.removeItem('usuario');
    this.usuario.set(null);
    this.router.navigate(['/login']);
  }

  // Para que el perfil actualice la navbar al guardar cambios
  actualizarUsuarioLocal(usuario: Usuario): void {
    localStorage.setItem('usuario', JSON.stringify(usuario));
    this.usuario.set(usuario);
  }

  private leerUsuarioGuardado(): Usuario | null {
    const guardado = localStorage.getItem('usuario');
    return guardado ? JSON.parse(guardado) : null;
  }
}