
import { Routes } from '@angular/router';

import { Login } from './pages/login/login';
import { Register } from './pages/register/register';
import { Dashboard } from './pages/dashboard/dashboard';
import { Catalogue } from './pages/catalogue/catalogue';
import { FormationDetail } from './pages/formation-detail/formation-detail';
import { Favoris } from './pages/favoris/favoris';
import { Recommendations } from './pages/recommendations/recommendations';
import { AdminDashboard } from './pages/admin-dashboard/admin-dashboard';
import { AdminFormations } from './pages/admin-formations/admin-formations';
import { authGuard, adminGuard } from './guards/auth-guard';

export const routes: Routes = [
  { path: 'login', component: Login },
  { path: 'register', component: Register },

  { path: 'dashboard', component: Dashboard, canActivate: [authGuard] },
  { path: 'catalogue', component: Catalogue, canActivate: [authGuard] },
  { path: 'formation/:id', component: FormationDetail, canActivate: [authGuard] },
  { path: 'favoris', component: Favoris, canActivate: [authGuard] },
  { path: 'recommendations', component: Recommendations, canActivate: [authGuard] },

  { path: 'admin-dashboard', component: AdminDashboard, canActivate: [adminGuard] },
  { path: 'admin-formations', component: AdminFormations, canActivate: [adminGuard] },

  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: '**', redirectTo: 'login' }
];
