import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_URL } from '../core/api.config';

export interface Estudiante {
  id: number;
  matricula: string;
  nombre: string;
  email?: string;
  activo: number;
}

export interface EstudianteCreate {
  matricula: string; nombre: string; email?: string;
}

@Injectable({ providedIn: 'root' })
export class EstudiantesService {
  private readonly url = `${API_URL}/estudiantes`;
  constructor(private readonly http: HttpClient) {}

  list(search?: string): Observable<Estudiante[]> {
    let params = new HttpParams();
    if (search?.trim()) params = params.set('search', search.trim());
    return this.http.get<Estudiante[]>(this.url, { params });
  }

  get(id: number): Observable<Estudiante> {
    return this.http.get<Estudiante>(`${this.url}/${id}`);
  }

  create(body: EstudianteCreate): Observable<void> {
    return this.http.post<void>(this.url, body);
  }
}