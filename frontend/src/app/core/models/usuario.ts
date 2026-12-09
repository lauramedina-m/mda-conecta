// Igual que la entidad Rol del back
export interface Rol {
  idRol: number;
  nombre: string; // ADMINISTRADOR, LIDER, MIEMBRO o VISITANTE
}

// Igual que el UsuarioDto
export interface Usuario {
  idUsuario: number;
  nombre: string;
  primerApellido: string;
  segundoApellido?: string;
  email: string;
  nombreRol: string;
}