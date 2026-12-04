
import { Component } from '@angular/core';
import { RouterLink, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.scss'
})
export class Login {

  email = '';
  password = '';

  errorMessage = '';
  successMessage = '';
  loading = false;

  constructor(
    private auth: Auth,
    private router: Router
  ) {}

  seConnecter() {
    this.errorMessage = '';
    this.successMessage = '';
    this.loading = true;

    this.auth.login({
      email: this.email,
      password: this.password
    }).subscribe({
      next: (response) => {
        sessionStorage.setItem('token', response.token);

        this.successMessage = response.message;
        this.loading = false;

        // Lire le rôle depuis le token JWT
        const payload = JSON.parse(
          atob(response.token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/'))
        );

        const role = String(payload.role || '')
          .replace('ROLE_', '')
          .toUpperCase();

        setTimeout(() => {
          if (role === 'ADMIN') {
            this.router.navigate(['/admin-dashboard']);
          } else {
            this.router.navigate(['/dashboard']);
          }
        }, 1000);
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Email ou mot de passe incorrect.';
        this.loading = false;
      }
    });
  }
}
