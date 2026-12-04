import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { forkJoin } from 'rxjs';

import { Auth } from '../../services/auth';
import { InteractionService } from '../../services/interaction';
import { FormationService, Formation } from '../../services/formation';
import { NotificationService } from '../../shared/notification';

@Component({
  selector: 'app-favoris',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './favoris.html',
  styleUrl: './favoris.scss'
})
export class Favoris implements OnInit {

  formations: Formation[] = [];
  favoriteInteractions: { id: number; formationId: number }[] = [];
  loading = true;
  errorMessage = '';

  constructor(
    private authService: Auth,
    private interactionService: InteractionService,
    private formationService: FormationService,
    private notificationService: NotificationService
  ) {}

  ngOnInit(): void {
    this.authService.getMyProfile().subscribe({
      next: (user) => {
        this.chargerFavoris(user.id);
      },
      error: (error) => {
        console.error('Erreur profil :', error);
        this.errorMessage = 'Impossible de récupérer votre profil.';
        this.loading = false;
      }
    });
  }

  chargerFavoris(studentId: number): void {
    this.interactionService.getFavoris(studentId).subscribe({
      next: (favoris) => {
        this.favoriteInteractions = favoris.map(favori => ({
          id: favori.id,
          formationId: favori.formationId
        }));

        if (favoris.length === 0) {
          this.formations = [];
          this.loading = false;
          return;
        }

        const demandes = favoris.map(favori =>
          this.formationService.getById(favori.formationId)
        );

        forkJoin(demandes).subscribe({
          next: (formations) => {
            this.formations = formations;
            this.loading = false;
          },
          error: (error) => {
            console.error('Erreur chargement formations :', error);
            this.errorMessage =
              'Impossible de charger les formations favorites.';
            this.loading = false;
          }
        });
      },
      error: (error) => {
        console.error('Erreur favoris :', error);
        this.errorMessage = 'Impossible de charger vos favoris.';
        this.loading = false;
      }
    });
  }

  retirerDesFavoris(formationId: number): void {
    const favori = this.favoriteInteractions.find(
      item => item.formationId === formationId
    );

    if (!favori) return;

    this.interactionService.supprimerFavori(favori.id).subscribe({
      next: () => {
        this.favoriteInteractions =
          this.favoriteInteractions.filter(item => item.id !== favori.id);

        this.formations =
          this.formations.filter(item => item.id !== formationId);

        this.notificationService.success(
          'Formation retirée des favoris.'
        );
      },
      error: (error) => {
        console.error('Erreur suppression favori :', error);
        this.notificationService.error(
          'Impossible de retirer cette formation des favoris.'
        );
      }
    });
  }
}
