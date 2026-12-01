import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'vehicles', pathMatch: 'full' },
  {
    path: 'vehicles',
    loadComponent: () =>
      import('./features/vehicles/vehicle-list/vehicle-list').then(
        (m) => m.VehicleList
      ),
  },
  {
    path: 'requests/new',
    loadComponent: () =>
      import('./features/requests/request-form/request-form').then(
        (m) => m.RequestForm
      ),
  },
];
