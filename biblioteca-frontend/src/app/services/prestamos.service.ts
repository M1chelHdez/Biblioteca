import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Prestamo {
  id: number;

  libroId: number;
  libroIsbn?: string;
  libroTitulo?: string;

  estudianteId: number;
  estudianteMatricula?: string;
  estudianteNombre?: string;

  fechaPrestamo?: string;
  fechaVencimiento?: string;
  fechaDevolucion?: string;

  estado: 'ACTIVO' | 'DEVUELTO' | string;
}

@Injectable({ providedIn: 'root' })
export class PrestamosService {
  private readonly base = `http://localhost:8080/api/prestamos`;

  constructor(private readonly http: HttpClient) {}

  list(): Observable<Prestamo[]> {
    return this.http.get<Prestamo[]>(this.base);
  }


  create(data: { estudianteId: number; libroId: number }): Observable<void> {
    return this.http.post<void>(this.base, data);
  }

  devolver(id: number): Observable<void> {
    return this.http.put<void>(`${this.base}/${id}/devolver`, {});
  }
}