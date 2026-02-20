import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators, FormGroup, FormControl } from '@angular/forms';
import { EstudiantesService, Estudiante } from '../../services/estudiantes.service';
import { debounceTime, distinctUntilChanged } from 'rxjs/operators';

@Component({
  selector: 'app-estudiantes',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './estudiantes.component.html',
  styleUrl: './estudiantes.component.css'
})
export class EstudiantesComponent implements OnInit {
  estudiantes: Estudiante[] = [];
  error = '';

  // búsqueda automática
  searchCtrl = new FormControl<string>('', { nonNullable: true });

  form: FormGroup;

  constructor(
    private readonly fb: FormBuilder,
    private readonly srv: EstudiantesService
  ) {
    this.form = this.fb.group({
      matricula: ['', [Validators.required, Validators.maxLength(30)]],
      nombre: ['', [Validators.required, Validators.maxLength(120)]],
      email: ['']
    });
  }

  ngOnInit(): void {
    this.load('');

    this.searchCtrl.valueChanges
      .pipe(debounceTime(350), distinctUntilChanged())
      .subscribe(v => this.load(v));
  }

  load(search: string) {
    this.srv.list(search).subscribe({
      next: (data) => { this.estudiantes = data; this.error = ''; },
      error: (e) => this.error = e?.error?.message || 'Error cargando estudiantes'
    });
  }

  create() {
    this.error = '';
    if (this.form.invalid) return;

    const v = this.form.value;

    this.srv.create({
      matricula: String(v.matricula || '').trim(),
      nombre: String(v.nombre || '').trim(),
      email: String(v.email || '').trim() || undefined
    }).subscribe({
      next: () => {
        this.form.reset({ matricula:'', nombre:'', email:'' });
        this.load(this.searchCtrl.value);
      },
      error: (e) => this.error = e?.error?.message || 'Error creando estudiante'
    });
  }
}
