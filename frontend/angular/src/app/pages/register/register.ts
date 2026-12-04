import { Component } from '@angular/core';
import { RouterLink, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './register.html',
  styleUrl: './register.scss'
})
export class Register {

  fullName = '';
  email = '';
  password = '';
  academicLevel = '';
  interests = '';
  preferredFormat = '';

  errorMessage = '';
  successMessage = '';
  loading = false;

  constructor(
    private auth: Auth,
    private router: Router
  ) {}

  sInscrire() {
    this.errorMessage = '';
    this.successMessage = '';
    this.loading = true;

    this.auth.register({
      fullName: this.fullName,
      email: this.email,
      password: this.password,
      academicLevel: this.academicLevel,
      interests: this.interests,
      preferredFormat: this.preferredFormat
    }).subscribe({
      next: (response) => {
        this.successMessage = response.message;
        this.loading = false;

        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 1500);
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || "L'inscription a échoué. Vérifiez vos informations.";
        this.loading = false;
      }
    });
  }
}