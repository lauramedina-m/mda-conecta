import { Usuario } from './usuario';

// Lo que el front envía al hacer login
export interface LoginRequest {
  email: string;
  password: string;
}

// Lo que el back devuelve si el login es correcto
export interface LoginResponse {
  token: string;
  usuario: Usuario;
}

// Lo que el front envía al registrarse (el back le pone el rol MIEMBRO por seguridad)
export interface RegistroRequest {
  nombre: string;
  primerApellido: string;
  segundoApellido?: string;
  email: string;
  password: string;
}
