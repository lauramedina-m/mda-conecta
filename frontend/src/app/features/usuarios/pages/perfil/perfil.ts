import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../../core/services/auth-service';
import { UsuarioService } from '../../../../core/services/usuario-service';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-perfil',
  styleUrl: './perfil.css',
  templateUrl: './perfil.html',
})
export class Perfil {
  private fb = inject(FormBuilder);
  protected auth = inject(AuthService);
  private usuarioService = inject(UsuarioService);

  protected mensaje = signal('');

  // Rellenamos el formulario con los datos del usuario que ha iniciado sesión
  private usuario = this.auth.usuario()!;
  protected form = this.fb.nonNullable.group({
    nombre: [this.usuario.nombre, [Validators.required, Validators.maxLength(50)]],
    primerApellido: [this.usuario.primerApellido, [Validators.required, Validators.maxLength(60)]],
    segundoApellido: [this.usuario.segundoApellido ?? '', Validators.maxLength(60)],
  });

  guardar(): void {
    if (this.form.invalid) return;
    this.usuarioService.actualizar(this.usuario.idUsuario, this.form.getRawValue()).subscribe({
      next: (actualizado) => {
        this.auth.actualizarUsuarioLocal(actualizado);
        this.mensaje.set('Datos guardados');
      },
      error: () => this.mensaje.set('No se han podido guardar los cambios'),
    });
  }
}