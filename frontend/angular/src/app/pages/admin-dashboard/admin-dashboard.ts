
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { forkJoin } from 'rxjs';

import { FormationService, Formation } from '../../services/formation';
import { InteractionService } from '../../services/interaction';
import { FeedbackService, Feedback } from '../../services/feedback';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './admin-dashboard.html',
  styleUrl: './admin-dashboard.scss'
})
export class AdminDashboard implements OnInit {

  formations: Formation[] = [];
  interactions: any[] = [];
  feedbacks: Feedback[] = [];

  totalFormations = 0;
  totalConsultations = 0;
  totalFavoris = 0;
  totalAcceptees = 0;
  totalRefusees = 0;

  formationsParCategorie: { category: string; count: number }[] = [];

  formationsPopulaires: {
    title: string;
    consultations: number;
  }[] = [];

  loading = true;
  errorMessage = '';

  constructor(
    private formationService: FormationService,
    private interactionService: InteractionService,
    private feedbackService: FeedbackService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.chargerStatistiques();
  }

  chargerStatistiques(): void {
    forkJoin({
      formations: this.formationService.getAll(),
      interactions: this.interactionService.getAllInteractions(),
      feedbacks: this.feedbackService.getAllFeedbacks()
    }).subscribe({
      next: (data) => {
        this.formations = data.formations;
        this.interactions = data.interactions;
        this.feedbacks = data.feedbacks;

        this.calculerStatistiques();

        this.loading = false;
      },
      error: (error) => {
        console.error('Erreur chargement statistiques :', error);
        this.errorMessage =
          'Impossible de charger les statistiques. Vérifiez les services backend.';
        this.loading = false;
      }
    });
  }

  calculerStatistiques(): void {

    // Nombre total de formations
    this.totalFormations = this.formations.length;

    // Nombre de consultations
    this.totalConsultations = this.interactions.filter(
      interaction => interaction.type === 'VIEW'
    ).length;

    // Nombre de favoris
    this.totalFavoris = this.interactions.filter(
      interaction => interaction.type === 'FAVORITE'
    ).length;

    // Nombre de recommandations acceptées et refusées
    this.totalAcceptees = this.feedbacks.filter(
      feedback => feedback.decision === 'ACCEPTED'
    ).length;

    this.totalRefusees = this.feedbacks.filter(
      feedback => feedback.decision === 'REJECTED'
    ).length;

    // Nombre de formations par catégorie
    const categories: { [key: string]: number } = {};

    this.formations.forEach(formation => {
      const category = formation.category || 'Non classée';
      categories[category] = (categories[category] || 0) + 1;
    });

    this.formationsParCategorie = Object.entries(categories).map(
      ([category, count]) => ({ category, count })
    );

    // Formations les plus consultées
    const consultations: { [key: number]: number } = {};

    this.interactions
      .filter(interaction => interaction.type === 'VIEW')
      .forEach(interaction => {
        consultations[interaction.formationId] =
          (consultations[interaction.formationId] || 0) + 1;
      });

    this.formationsPopulaires = this.formations
      .map(formation => ({
        title: formation.title,
        consultations: consultations[formation.id] || 0
      }))
      .sort((a, b) => b.consultations - a.consultations)
      .slice(0, 5);
  }
  deconnecter(): void {
    sessionStorage.removeItem('token');
    this.router.navigate(['/login']);
  }
}
