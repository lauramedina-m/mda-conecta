// Tablas "rol" y "usuario" de la base de datos
export interface Rol {
  id: number;
  nombre: 'ADMINISTRADOR' | 'LIDER' | 'MIEMBRO' | 'VISITANTE';
}

export interface Usuario {
  id: number;
  nombre: string;
  primerApellido: string;
  segundoApellido?: string;
  email: string;
  rol: Rol;
  // Sin contraseña
}
