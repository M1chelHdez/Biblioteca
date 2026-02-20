import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators, FormsModule, FormGroup } from '@angular/forms';

import { PrestamosService, Prestamo } from '../../services/prestamos.service';
import { EstudiantesService, Estudiante } from '../../services/estudiantes.service';
import { Libro, LibrosService } from '../../services/libros.service';

@Component({
  selector: 'app-prestamos',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, FormsModule],
  templateUrl: './prestamos.component.html',
  styleUrl: './prestamos.component.css'
})
export class PrestamosComponent implements OnInit {

  prestamos: Prestamo[] = [];
  estudiantes: Estudiante[] = [];
  libros: Libro[] = [];

  error = '';
  form: FormGroup;

  constructor(
    private readonly fb: FormBuilder,
    private readonly prestamosSrv: PrestamosService,
    private readonly estudiantesSrv: EstudiantesService,
    private readonly librosSrv: LibrosService
  ) {
    this.form = this.fb.group({
      estudianteId: [null, Validators.required],
      libroId: [null, Validators.required]
    });
  }

  ngOnInit(): void {
    this.loadAll();
  }

  loadAll(): void {
    this.loadPrestamos();

    this.estudiantesSrv.list('').subscribe({
      next: (data) => this.estudiantes = data,
      error: () => this.error = 'Error cargando estudiantes'
    });

    this.librosSrv.list('').subscribe({
      next: (data) => this.libros = data,
      error: () => this.error = 'Error cargando libros'
    });
  }

  loadPrestamos(): void {
    this.prestamosSrv.list().subscribe({
      next: (data) => this.prestamos = data,
      error: () => this.error = 'Error cargando préstamos'
    });
  }

  prestar(): void {
    this.error = '';

    const estudianteId: number | null = this.form.get('estudianteId')?.value ?? null;
    const libroId: number | null = this.form.get('libroId')?.value ?? null;

    if (estudianteId == null || libroId == null) {
      this.error = 'Selecciona estudiante y libro';
      return;
    }

    this.prestamosSrv.create({ estudianteId, libroId }).subscribe({
      next: () => {
        this.form.reset({ estudianteId: null, libroId: null });
        this.loadPrestamos();
      },
      error: (e: unknown) => {
        const anyErr = e as any;
        this.error = anyErr?.error?.message || 'Error creando préstamo';
      }
    });
  }

  devolver(id: number): void {
    this.error = '';
    this.prestamosSrv.devolver(id).subscribe({
      next: () => this.loadPrestamos(),
      error: (e: unknown) => {
        const anyErr = e as any;
        this.error = anyErr?.error?.message || 'Error al devolver';
      }
    });
  }
}
