import { Component, inject, signal } from '@angular/core';
import { Rol, Usuario } from '../../../../core/models/usuario';
import { UsuarioService } from '../../../../core/services/usuario-service';

@Component({
  imports: [],
  selector: 'app-admin-usuarios',
  styleUrl: './admin-usuarios.css',
  templateUrl: './admin-usuarios.html',
})
export class AdminUsuarios {
  private usuarioService = inject(UsuarioService);

  protected usuarios = signal<Usuario[]>([]);
  protected roles = signal<Rol[]>([]);
  protected error = signal('');

  constructor() {
    this.cargar();
    this.usuarioService.listarRoles().subscribe((r) => this.roles.set(r));
  }

  cargar(): void {
    this.usuarioService.listar().subscribe({
      next: (lista) => this.usuarios.set(lista),
      error: () => this.error.set('No se han podido cargar los usuarios'),
    });
  }

  cambiarRol(usuario: Usuario, evento: Event): void {
    const nombreRol = (evento.target as HTMLSelectElement).value;
+    this.usuarioService.cambiarRol(usuario.idUsuario, nombreRol).subscribe(() => this.cargar());
  }

  eliminar(usuario: Usuario): void {
    if (!confirm(`¿Eliminar la cuenta de ${usuario.nombre}?`)) return;
    this.usuarioService.eliminar(usuario.idUsuario).subscribe(() => this.cargar());
  }
}
