import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../../core/services/auth-service';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-registro',
  styleUrl: './registro.css',
  templateUrl: './registro.html',
})
export class Registro {
  private fb = inject(FormBuilder);
  private auth = inject(AuthService);
  private router = inject(Router);

  protected error = signal('');

  // Los límites de longitud son los mismos que los VARCHAR de la tabla usuario
  protected form = this.fb.nonNullable.group({
    nombre: ['', [Validators.required, Validators.maxLength(50)]],
    primerApellido: ['', [Validators.required, Validators.maxLength(60)]],
    segundoApellido: ['', Validators.maxLength(60)],
    email: ['', [Validators.required, Validators.email, Validators.maxLength(120)]],
    password: ['', [Validators.required, Validators.minLength(8)]],
  });

  enviar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.auth.registro(this.form.getRawValue()).subscribe({
      next: () => this.router.navigate(['/login']),
      error: () => this.error.set('No se ha podido crear la cuenta. ¿Ese email ya está registrado?'),
    });
  }
}