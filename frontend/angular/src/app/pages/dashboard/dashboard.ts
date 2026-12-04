import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';

import { Auth } from '../../services/auth';
import { InteractionService } from '../../services/interaction';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss'
})
export class Dashboard implements OnInit {

  favoritesCount = 0;

  constructor(
    private router: Router,
    private authService: Auth,
    private interactionService: InteractionService
  ) {}

  ngOnInit(): void {
    this.authService.getMyProfile().subscribe({
      next: (user) => {
        this.interactionService.getFavoris(user.id).subscribe({
          next: (favoris) => {
            this.favoritesCount = favoris.length;
          },
          error: (error) => {
            console.error('Erreur chargement compteur favoris :', error);
          }
        });
      },
      error: (error) => {
        console.error('Erreur récupération profil :', error);
      }
    });
  }

  deconnexion(): void {
    sessionStorage.removeItem('token');
    this.router.navigate(['/login']);
  }
}