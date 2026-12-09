import { Usuario } from './usuario';
import { Ministerio } from './ministerio';

// Tabla "pertenencia": qué usuario está en qué ministerio
export interface Pertenencia {
  id: number;
  usuario: Usuario;
  ministerio: Ministerio;
  fechaAlta: string;
}
