import { HttpInterceptorFn } from '@angular/common/http';

// Se ejecuta antes de CADA petición HTTP: si hay token, lo añade a la cabecera
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('token');

  if (token) {
    const reqConToken = req.clone({
      setHeaders: { Authorization: `Bearer ${token}` },
    });
    return next(reqConToken);
  }

  return next(req);
};
