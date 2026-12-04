import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { FeedbackService } from '../../services/feedback';

import { Auth } from '../../services/auth';
import {
  RecommendationService,
  RecommendedFormation
} from '../../services/recommendation';

@Component({
  selector: 'app-recommendations',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './recommendations.html',
  styleUrl: './recommendations.scss'
})
export class Recommendations implements OnInit {

  recommendations: RecommendedFormation[] = [];

  loading = true;
  errorMessage = '';
  studentId: number | null = null;
  feedbacks: { [formationId: number]: string } = {};

  constructor(
    private authService: Auth,
    private recommendationService: RecommendationService,
    private feedbackService: FeedbackService
  ) {}

  ngOnInit(): void {
    this.authService.getMyProfile().subscribe({

      next: (user) => {
        this.studentId = user.id;

        const interests = typeof user.interests === 'string'
          ? user.interests.split(',').map((item: string) => item.trim()).filter(Boolean)
          : Array.isArray(user.interests)
            ? user.interests
            : [];

        const request = {
          academicLevel: user.academicLevel ?? '',
          interests: interests,
          preferredFormat: user.preferredFormat ?? ''
        };

        this.chargerRecommandations(request);
      },

      error: (error) => {
        console.error('Erreur récupération profil :', error);
        this.errorMessage = 'Impossible de récupérer votre profil.';
        this.loading = false;
      }
    });
  }

  chargerRecommandations(request: {
    academicLevel: string;
    interests: string[];
    preferredFormat: string;
  }): void {

    if (this.studentId === null) {
      this.loading = false;
      return;
    }

    this.recommendationService
      .getRecommendations(this.studentId, request)
      .subscribe({

        next: (response) => {
          this.recommendations = response.recommendations ?? [];
          this.loading = false;
          console.log('RECOMMANDATIONS :', response);
        },

        error: (error) => {
          console.error('Erreur recommandations :', error);
          this.errorMessage = 'Impossible de générer vos recommandations.';
          this.loading = false;
        }
      });
  }
  donnerFeedback(formationId: number, decision: string): void {

    if (this.studentId === null) {
      return;
    }

    if (this.feedbacks[formationId]) {
      return;
    }

    const feedback = {
      studentId: this.studentId,
      formationId: formationId,
      decision: decision
    };

    this.feedbackService.envoyerFeedback(feedback).subscribe({

      next: () => {
        this.feedbacks[formationId] = decision;

        console.log('Feedback enregistré :', feedback);

        alert(
          decision === 'ACCEPTED'
            ? 'Merci ! Vous avez accepté cette recommandation.'
            : 'Votre refus a bien été enregistré.'
        );
      },

      error: (error) => {
        console.error('Erreur enregistrement feedback :', error);
        alert('Impossible d’enregistrer votre décision.');
      }

    });
  }
}