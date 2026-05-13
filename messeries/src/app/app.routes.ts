import { Routes } from '@angular/router';
import { SeriesComponent } from './series/series';
import { AddSerieComponent } from './add-serie/add-serie';
import { UpdateSerieComponent } from './update-serie/update-serie';
import { RechercheParPaysComponent } from './recherche-par-pays/recherche-par-pays';
import { RechercheParTitreComponent } from './recherche-par-titre/recherche-par-titre';
import { ListePaysComponent } from './liste-pays/liste-pays';
import { LoginComponent } from './login/login';
import { ForbiddenComponent } from './forbidden/forbidden';
import { RegisterComponent } from './register/register';
import { VerifEmailComponent } from './verif-email/verif-email';
import { UserProfileComponent } from './user-profile/user-profile.component';
import { canActivateAuthRole } from './guards/auth-role.guard';

export const routes: Routes = [
  { path: 'series', component: SeriesComponent, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' } },
  { path: 'add-serie', component : AddSerieComponent, canActivate:[canActivateAuthRole], data: { role: 'ADMIN' } }, 
  { path: 'updateSerie/:id', component: UpdateSerieComponent, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' } },
  { path: 'rechercheParPays', component: RechercheParPaysComponent },
  { path: 'rechercheParTitre', component: RechercheParTitreComponent },
  { path: 'listePays', component: ListePaysComponent, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' } },
  { path: 'app-forbidden', component: ForbiddenComponent },
  { path: 'forbidden', component: ForbiddenComponent },
  { path: '', redirectTo: 'series', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'verifEmail', component: VerifEmailComponent },
  { path: 'profile', component: UserProfileComponent }
];
