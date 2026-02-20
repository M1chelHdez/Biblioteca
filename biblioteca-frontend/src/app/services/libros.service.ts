import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_URL } from '../core/api.config';

export interface Libro {
  id: number;
  isbn: string;
  titulo: string;
  autor: string;
  editorial?: string;
  anio?: number;
  activo: number;
}

export interface LibroCreate {
  isbn: string; titulo: string; autor: string; editorial?: string; anio?: number;
}

export interface LibroUpdate {
  titulo: string; autor: string; editorial?: string; anio?: number;
}

@Injectable({ providedIn: 'root' })
export class LibrosService {
  private readonly url = `${API_URL}/libros`;
  constructor(private readonly http: HttpClient) {}

  list(search?: string): Observable<Libro[]> {
    let params = new HttpParams();
    if (search?.trim()) params = params.set('search', search.trim());
    return this.http.get<Libro[]>(this.url, { params });
  }

  get(id: number): Observable<Libro> {
    return this.http.get<Libro>(`${this.url}/${id}`);
  }

  create(body: LibroCreate): Observable<void> {
    return this.http.post<void>(this.url, body);
  }

  update(id: number, body: LibroUpdate): Observable<void> {
    return this.http.put<void>(`${this.url}/${id}`, body);
  }
}