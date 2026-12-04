import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

export interface PopupConfig {
  title: string;
  message: string;
  type: 'success' | 'error' | 'warning' | 'info' | 'confirm';
  showCancel?: boolean;
  confirmText?: string;
  cancelText?: string;
}

@Injectable({
  providedIn: 'root'
})
export class NotificationService {

  private popupSubject = new Subject<PopupConfig>();

  popup$ = this.popupSubject.asObservable();

  success(message: string, title = 'Succès'): void {
    this.show({ title, message, type: 'success' });
  }

  error(message: string, title = 'Erreur'): void {
    this.show({ title, message, type: 'error' });
  }

  warning(message: string, title = 'Attention'): void {
    this.show({ title, message, type: 'warning' });
  }

  info(message: string, title = 'Information'): void {
    this.show({ title, message, type: 'info' });
  }

  confirm(message: string, title = 'Confirmation'): void {
    this.show({
      title,
      message,
      type: 'confirm',
      showCancel: true,
      confirmText: 'Confirmer',
      cancelText: 'Annuler'
    });
  }

  private show(config: PopupConfig): void {
    this.popupSubject.next(config);
  }
}