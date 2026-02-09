import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: 'admin',
    children: [
      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full'
      },
      {
        path: 'dashboard',
        loadComponent: () => import('./component/admin/dashboard/dashboard').then(m => m.Dashboard)
      },
      {
        path: 'events',
        loadComponent: () => import('./component/admin/events/events').then(m => m.Events)
      }
    ]
  },
  {
    path: 'user',
    children: [
      {
        path: '',
        loadComponent: () => import('./component/user/home/home').then(m => m.Home)
      },
      {
        path: 'event/:id',
        loadComponent: () => import('./component/event-detail/event-detail').then(m => m.EventDetail)
      }
    ]
  },
  {
    path: '',
    redirectTo: '/user',
    pathMatch: 'full'
  },
];
