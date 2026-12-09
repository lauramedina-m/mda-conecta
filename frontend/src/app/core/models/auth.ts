// Lo que el front envía al hacer login
export interface LoginRequest {
  email: string;
  password: string;
}

// Lo que el front envía al registrarse
export interface RegistroRequest {
  nombre: string;
  primerApellido: string;
  segundoApellido?: string;
  email: string;
  password: string;
}