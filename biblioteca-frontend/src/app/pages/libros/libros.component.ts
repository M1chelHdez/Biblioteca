import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { LibrosService, Libro } from '../../services/libros.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-libros',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './libros.component.html',
  styleUrl: './libros.component.css'
})
export class LibrosComponent implements OnInit {
  libros: Libro[] = [];
  selected: Libro | null = null;

  search = '';
  error = '';

  formMode: 'create' | 'edit' = 'create';
  private editingId: number | null = null;

  form: FormGroup;

  constructor(
    private readonly fb: FormBuilder,
    private readonly librosSrv: LibrosService
  ) {
    this.form = this.fb.group({
      isbn: ['', [Validators.required, Validators.maxLength(20)]],
      titulo: ['', [Validators.required, Validators.maxLength(200)]],
      autor: ['', [Validators.required, Validators.maxLength(150)]],
      editorial: [''],
      anio: [null]
    });
  }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.librosSrv.list(this.search).subscribe({
      next: (data) => {
        this.libros = data;
        this.error = '';
      },
      error: (e) => {
        this.error = e?.error?.message || 'Error cargando libros';
      }
    });
  }

  select(l: Libro): void {
    this.selected = l;
  }

  modoCrear(): void {
    this.formMode = 'create';
    this.editingId = null;
    this.selected = null;
    this.form.reset({ isbn: '', titulo: '', autor: '', editorial: '', anio: null });
  }

  modoEditar(l: Libro): void {
    this.formMode = 'edit';
    this.editingId = l.id;
    this.selected = l;

    this.form.patchValue({
      isbn: l.isbn,
      titulo: l.titulo,
      autor: l.autor,
      editorial: l.editorial || '',
      anio: l.anio ?? null
    });
  }

  save(): void {
    this.error = '';
    const v = this.form.value;

    if (this.formMode === 'create') {
      this.librosSrv.create({
        isbn: String(v.isbn || '').trim(),
        titulo: String(v.titulo || '').trim(),
        autor: String(v.autor || '').trim(),
        editorial: String(v.editorial || '').trim() || undefined,
        anio: v.anio ?? undefined
      }).subscribe({
        next: () => {
          this.load();
          this.modoCrear();
        },
        error: (e) => this.error = e?.error?.message || 'Error creando libro'
      });

    } else if (this.editingId != null) {
      this.librosSrv.update(this.editingId, {
        titulo: String(v.titulo || '').trim(),
        autor: String(v.autor || '').trim(),
        editorial: String(v.editorial || '').trim() || undefined,
        anio: v.anio ?? undefined
      }).subscribe({
        next: () => {
          // refresca lista y detalle
          this.load();
          if (this.selected?.id === this.editingId) {
            this.selected = { ...this.selected, ...this.form.value, id: this.editingId };
          }
        },
        error: (e) => this.error = e?.error?.message || 'Error actualizando libro'
      });
    }
  }
}