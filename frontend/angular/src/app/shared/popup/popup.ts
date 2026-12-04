import { Component, Input, Output, EventEmitter } from '@angular/core';

@Component({
  selector: 'app-popup',
  standalone: true,
  imports: [],
  templateUrl: './popup.html',
  styleUrl: './popup.scss'
})
export class Popup {

  @Input() visible = false;

  @Input() title = 'Information';

  @Input() message = '';

  @Input() type: 'success' | 'error' | 'warning' | 'info' | 'confirm' = 'info';

  @Input() showCancel = false;

  @Input() confirmText = 'Confirmer';

  @Input() cancelText = 'Annuler';

  @Output() closed = new EventEmitter<void>();

  @Output() confirmed = new EventEmitter<void>();

  fermer(): void {
    this.closed.emit();
  }

  confirmer(): void {
    this.confirmed.emit();
  }
}