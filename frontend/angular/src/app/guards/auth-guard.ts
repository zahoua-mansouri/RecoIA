
import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';

export const authGuard: CanActivateFn = () => {
  const router = inject(Router);
  const token = sessionStorage.getItem('token');

  if (token) {
    return true;
  }

  return router.createUrlTree(['/login']);
};

export const adminGuard: CanActivateFn = () => {
  const router = inject(Router);
  const token = sessionStorage.getItem('token');

  if (!token) {
    return router.createUrlTree(['/login']);
  }

  try {
    const payload = JSON.parse(
      atob(token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/'))
    );

    const role = String(payload.role ?? '')
      .replace('ROLE_', '')
      .toUpperCase();

    if (role === 'ADMIN') {
      return true;
    }

    return router.createUrlTree(['/dashboard']);

  } catch (error) {
    console.error('Token invalide :', error);
    return router.createUrlTree(['/login']);
  }
};
