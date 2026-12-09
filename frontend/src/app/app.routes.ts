import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth-guard';
import { adminGuard } from './core/guards/admin-guard';

export const routes: Routes = [
  // Página principal (la rellenará el Bloque 2)
  {
    path: '',
    loadComponent: () => import('./features/publico/pages/landing/landing').then((m) => m.Landing),
  },

  // ===== BLOQUE 1: seguridad, usuarios y ministerios =====
  {
    path: 'login',
    loadComponent: () => import('./features/auth/pages/login/login').then((m) => m.Login),
  },
  {
    path: 'registro',
    loadComponent: () => import('./features/auth/pages/registro/registro').then((m) => m.Registro),
  },
  {
    path: 'perfil',
    canActivate: [authGuard],
    loadComponent: () => import('./features/usuarios/pages/perfil/perfil').then((m) => m.Perfil),
  },
  {
    path: 'admin/usuarios',
    canActivate: [authGuard, adminGuard],
    loadComponent: () =>
      import('./features/admin/pages/admin-usuarios/admin-usuarios').then((m) => m.AdminUsuarios),
  },
  {
    path: 'admin/ministerios',
    canActivate: [authGuard, adminGuard],
    loadComponent: () =>
      import('./features/admin/pages/admin-ministerios/admin-ministerios').then((m) => m.AdminMinisterios),
  },

  // ===== BLOQUE 2: eventos, inscripciones, contacto (pendiente) =====
  // ===== BLOQUE 3: turnos y materiales (pendiente) =====

  { path: '**', redirectTo: '' },
];