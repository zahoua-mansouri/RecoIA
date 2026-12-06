import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import { of } from 'rxjs';
import { switchMap } from 'rxjs/operators';

import { Formation } from '../../services/formation';
import { AdminFormationService } from '../../services/admin-formation';

@Component({
  selector: 'app-admin-formations',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './admin-formations.html',
  styleUrl: './admin-formations.scss'
})
export class AdminFormations implements OnInit {

  formations: Formation[] = [];

  formation: Formation = this.nouvelleFormation();

  selectedFile: File | null = null;
  // Image de la formation
  imageFile: File | null = null;
  imagePreview: string | null = null;

  // Formation sélectionnée pour la consultation
  selectedFormation: Formation | null = null;

  editing = false;
  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private adminFormationService: AdminFormationService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.chargerFormations();
  }

  nouvelleFormation(): Formation {
    return {
      id: 0,
      title: '',
      category: '',
      level: '',
      skills: '',
      format: '',
      description: '',
      durationHours: 0,
      price: 0,
      registrationUrl: '',
      imageUrl: '',
      videoUrl: ''
    };
  }

  chargerFormations(): void {
    this.loading = true;

    this.adminFormationService.getAll().subscribe({
      next: (data) => {
        this.formations = data;
        this.loading = false;
      },
      error: (error) => {
        console.error(error);
        this.errorMessage = 'Impossible de charger les formations.';
        this.loading = false;
      }
    });
  }

  enregistrerFormation(): void {
    this.errorMessage = '';
    this.successMessage = '';

    const operation = this.editing
      ? this.adminFormationService.modifier(
          this.formation.id,
          this.formation
        )
      : this.adminFormationService.ajouter({
          ...this.formation,
          id: null as any
        });

    operation.pipe(
      switchMap((savedFormation) => {

        // Si une nouvelle image a été sélectionnée
        if (this.imageFile) {
          return this.adminFormationService.uploadImage(
            savedFormation.id,
            this.imageFile
          );
        }

        // Sinon, conserver la formation sans nouvel upload
        return of(savedFormation);
      })
    ).subscribe({

      next: () => {
        this.successMessage = this.editing
          ? 'Formation modifiée avec succès.'
          : 'Formation ajoutée avec succès.';

        this.formation = this.nouvelleFormation();
        this.imageFile = null;
        this.imagePreview = null;
        this.editing = false;

        this.chargerFormations();
      },

      error: (error) => {
        console.error(error);

        this.errorMessage =
          'Une erreur est survenue lors de l’enregistrement ou de l’envoi de l’image.';
      }

    });
  }

  // Consulter les détails d'une formation
  consulterFormation(formation: Formation): void {
    this.selectedFormation = { ...formation };
  }

  // Fermer la fenêtre de consultation
  fermerConsultation(): void {
    this.selectedFormation = null;
  }

  modifierFormation(formation: Formation): void {
    this.formation = { ...formation };
    this.editing = true;
    this.imageFile = null;
    this.imagePreview = formation.imageUrl
      ? (formation.imageUrl.startsWith('http')
          ? formation.imageUrl
          : 'http://localhost:8082' + formation.imageUrl)
      : null;
    this.successMessage = '';
    this.errorMessage = '';

    // Fermer la consultation si elle est ouverte
    this.fermerConsultation();

    window.scrollTo({
      top: 0,
      behavior: 'smooth'
    });
  }

  supprimerFormation(id: number): void {
    if (!confirm('Voulez-vous vraiment supprimer cette formation ?')) {
      return;
    }

    this.adminFormationService.supprimer(id).subscribe({
      next: () => {
        this.successMessage = 'Formation supprimée avec succès.';
        this.chargerFormations();
      },
      error: (error) => {
        console.error(error);
        this.errorMessage = 'Impossible de supprimer cette formation.';
      }
    });
  }

  annulerModification(): void {
    this.formation = this.nouvelleFormation();
    this.editing = false;
    this.errorMessage = '';
    this.successMessage = '';
    this.imageFile = null;
    this.imagePreview = null;
  }

  // Récupérer le fichier sélectionné
onFileSelected(event: Event): void {
  const input = event.target as HTMLInputElement;

  if (input.files && input.files.length > 0) {
    this.selectedFile = input.files[0];
    this.errorMessage = '';
    this.successMessage = '';
  }
}

// Importer le catalogue CSV ou JSON
  importerCatalogue(): void {
    if (!this.selectedFile) {
      this.errorMessage = 'Veuillez sélectionner un fichier.';
      return;
    }

    const extension = this.selectedFile.name
      .split('.')
      .pop()
      ?.toLowerCase();

    let operation;

    if (extension === 'csv') {
      operation = this.adminFormationService.importerCSV(this.selectedFile);
    } else if (extension === 'json') {
      operation = this.adminFormationService.importerJSON(this.selectedFile);
    } else {
      this.errorMessage = 'Format non accepté. Choisissez un fichier CSV ou JSON.';
      return;
    }

    operation.subscribe({
      next: (data) => {
        this.successMessage = data.length + ' formation(s) importée(s) avec succès.';
        this.selectedFile = null;
        this.chargerFormations();
      },
      error: (error) => {
        console.error(error);
        this.errorMessage = 'Erreur lors de l’importation du catalogue.';
      }
    });
  }
  deconnecter(): void {
    sessionStorage.removeItem('token');
    this.router.navigate(['/login']);
  }

  onImageSelected(event: Event): void {
    const input = event.target as HTMLInputElement;

    if (!input.files || input.files.length === 0) {
      return;
    }

    const file = input.files[0];

    const allowedTypes = [
      'image/jpeg',
      'image/png',
      'image/webp'
    ];

    if (!allowedTypes.includes(file.type)) {
      this.errorMessage = 'Format invalide. Choisissez JPG, PNG ou WEBP.';
      input.value = '';
      return;
    }

    if (file.size > 5 * 1024 * 1024) {
      this.errorMessage = 'L’image ne doit pas dépasser 5 Mo.';
      input.value = '';
      return;
    }

    this.imageFile = file;
    this.imagePreview = URL.createObjectURL(file);

    this.errorMessage = '';
    this.successMessage = '';
  }

  supprimerImageSelectionnee(): void {
    this.imageFile = null;
    this.imagePreview = null;
  }
}
