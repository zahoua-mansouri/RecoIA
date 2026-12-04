import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { FormationService, Formation } from '../../services/formation';
import { FormsModule } from '@angular/forms';
import { Auth } from '../../services/auth';
import { InteractionService } from '../../services/interaction';
import { NotificationService } from '../../shared/notification';

@Component({
  selector: 'app-catalogue',
  standalone: true,
  imports: [CommonModule, RouterLink, FormsModule],
  templateUrl: './catalogue.html',
  styleUrl: './catalogue.scss'
})
export class Catalogue implements OnInit {

  formations: Formation[] = [];
  studentId: number | null = null;
  favoriteFormationIds: number[] = [];
  searchTerm = '';

  selectedCategory = '';
  selectedLevel = '';
  selectedFormat = '';

  get categories(): string[] {
    return [...new Set(this.formations.map(f => f.category).filter(Boolean))];
  }

  get levels(): string[] {
    return [...new Set(this.formations.map(f => f.level).filter(Boolean))];
  }

  get formats(): string[] {
    return [...new Set(this.formations.map(f => f.format).filter(Boolean))];
  }

  get filteredFormations(): Formation[] {
    const search = this.searchTerm.toLowerCase().trim();

    return this.formations.filter(formation => {
      const matchesSearch =
        !search ||
        formation.title.toLowerCase().includes(search) ||
        formation.category.toLowerCase().includes(search) ||
        formation.description.toLowerCase().includes(search);

      const matchesCategory =
        !this.selectedCategory ||
        formation.category === this.selectedCategory;

      const matchesLevel =
        !this.selectedLevel ||
        formation.level === this.selectedLevel;

      const matchesFormat =
        !this.selectedFormat ||
        formation.format === this.selectedFormat;

      return matchesSearch && matchesCategory && matchesLevel && matchesFormat;
    });
  }
  loading = true;
  errorMessage = '';

  constructor(
    private formationService: FormationService,
    private authService: Auth,
    private interactionService: InteractionService,
  private notificationService: NotificationService
  ) {}

  ngOnInit(): void {
    this.chargerFormations();

    this.authService.getMyProfile().subscribe({
      next: (user) => {
        console.log('PROFIL RÉCUPÉRÉ :', user);
        console.log('ID UTILISATEUR :', user.id);
        this.studentId = user.id;
        console.log('STUDENT ID :', this.studentId);
        this.chargerFavoris();
      },
      error: (error) => {
        console.error('ERREUR PROFIL :', error);
        console.log('STATUS HTTP :', error.status);
        console.log('MESSAGE :', error.error);
      }
    });
  }

  chargerFormations(): void {
    this.loading = true;
    this.errorMessage = '';

    this.formationService.getAll().subscribe({
      next: (data) => {
        this.formations = data;
        this.loading = false;
      },
      error: (error) => {
        console.error('Erreur catalogue :', error);
        this.errorMessage = 'Impossible de charger les formations.';
        this.loading = false;
      }
    });
  }

  chargerFavoris(): void {
    if (this.studentId === null) return;

    this.interactionService.getFavoris(this.studentId).subscribe({
      next: (favoris) => {
        this.favoriteFormationIds = favoris.map(
          favori => favori.formationId
        );
      },
      error: (error) => {
        console.error('Erreur chargement favoris :', error);
      }
    });
  }

  ajouterAuxFavoris(formationId: number): void {
  if (this.studentId === null) {
    this.notificationService.warning(
      'Veuillez vous connecter.'
    );
    return;
  }

  if (this.favoriteFormationIds.includes(formationId)) {
    this.notificationService.info(
      'Cette formation est déjà dans vos favoris.'
    );
    return;
  }

  this.interactionService.ajouterFavori(
      this.studentId,
      formationId
    ).subscribe({
      next: () => {
        this.favoriteFormationIds.push(formationId);
        this.notificationService.success(
          'Formation ajoutée aux favoris ❤️'
        );
      },
      error: (error) => {
        console.error('Erreur ajout favori :', error);
        this.notificationService.error(
          'Impossible d’ajouter cette formation aux favoris.'
        );
      }
    });
  }
}