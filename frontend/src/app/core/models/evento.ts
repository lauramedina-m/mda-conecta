// Este codigo  es iugual  a EventoDto del backend
export interface Evento {
  idEvento: number;
  titulo: string;
  descripcion: string;
  fechaHora: string;        // llega como texto: "2026-12-20T18:00:00"
  ubicacion: string;
  idMinisterio: number;
  nombreMinisterio: string;
  creadoPor: string | null;
}