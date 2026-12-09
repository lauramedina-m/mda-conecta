import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Ministerio } from '../../../../core/models/ministerio';
import { Pertenencia } from '../../../../core/models/pertenencia';
import { Usuario } from '../../../../core/models/usuario';
import { MinisterioService } from '../../../../core/services/ministerio-service';
import { UsuarioService } from '../../../../core/services/usuario-service';

@Component({
  imports: [FormsModule],
  selector: 'app-admin-ministerios',
  styleUrl: './admin-ministerios.css',
  templateUrl: './admin-ministerios.html',
})
export class AdminMinisterios {
  private ministerioService = inject(MinisterioService);
  private usuarioService = inject(UsuarioService);

  protected ministerios = signal<Ministerio[]>([]);
  protected usuarios = signal<Usuario[]>([]);
  protected seleccionado = signal<Ministerio | null>(null);
  protected miembros = signal<Pertenencia[]>([]);

  // Campos sencillos enlazados con [(ngModel)]
  protected nuevoNombre = '';
  protected usuarioParaAlta = 0;

  constructor() {
    this.cargarMinisterios();
    this.usuarioService.listar().subscribe((u) => this.usuarios.set(u));
  }

  cargarMinisterios(): void {
    this.ministerioService.listar().subscribe((m) => this.ministerios.set(m));
  }

  crear(): void {
    if (!this.nuevoNombre.trim()) return;
    this.ministerioService.crear(this.nuevoNombre.trim()).subscribe(() => {
      this.nuevoNombre = '';
      this.cargarMinisterios();
    });
  }

  eliminar(m: Ministerio): void {
    if (!confirm(`¿Eliminar el ministerio ${m.nombre}?`)) return;
    this.ministerioService.eliminar(m.idMinisterio).subscribe(() => {
      if (this.seleccionado()?.idMinisterio === m.idMinisterio) this.seleccionado.set(null);
      this.cargarMinisterios();
    });
  }

  verMiembros(m: Ministerio): void {
    this.seleccionado.set(m);
    this.ministerioService.miembros(m.idMinisterio).subscribe((p) => this.miembros.set(p));
  }

  darDeAlta(): void {
    const m = this.seleccionado();
    if (!m || !this.usuarioParaAlta) return;
    this.ministerioService.darDeAlta(this.usuarioParaAlta, m.idMinisterio).subscribe(() => {
      this.usuarioParaAlta = 0;
      this.verMiembros(m);
    });
  }

  darDeBaja(p: Pertenencia): void {
    this.ministerioService.darDeBaja(p.idUsuario, p.idMinisterio).subscribe(() => this.verMiembros(this.seleccionado()!));
  }
}
