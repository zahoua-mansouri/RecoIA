import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { FormationService, Formation } from '../../services/formation';

@Component({
  selector: 'app-formation-detail',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './formation-detail.html',
  styleUrl: './formation-detail.scss'
})
export class FormationDetail implements OnInit {

  formation: Formation | null = null;
  loading = true;
  errorMessage = '';

  constructor(
    private route: ActivatedRoute,
    private formationService: FormationService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));

    if (!id || isNaN(id)) {
      this.errorMessage = 'Identifiant de formation invalide.';
      this.loading = false;
      return;
    }

    this.formationService.getById(id).subscribe({
      next: (data) => {
        this.formation = data;
        this.loading = false;
      },
      error: (error) => {
        console.error('Erreur détail formation :', error);
        this.errorMessage = 'Impossible de charger cette formation.';
        this.loading = false;
      }
    });
  }
}