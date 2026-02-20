import { Routes } from '@angular/router';
import { LibrosComponent } from './pages/libros/libros.component';
import { EstudiantesComponent } from './pages/estudiantes/estudiantes.component';
import { PrestamosComponent } from './pages/prestamos/prestamos.component';

export const routes: Routes = [
    { path: '', pathMatch: 'full', redirectTo: 'libros' },
    { path: 'libros', component: LibrosComponent },
    { path: 'estudiantes', component: EstudiantesComponent },
    { path: 'prestamos', component: PrestamosComponent },
    { path: '**', redirectTo: 'libros' }
];
