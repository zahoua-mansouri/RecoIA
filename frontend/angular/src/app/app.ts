import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Popup } from './shared/popup/popup';
import { NotificationService, PopupConfig } from './shared/notification';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, Popup],
  template: `
    <router-outlet />

    <app-popup
      [visible]="popupVisible"
      [title]="popupConfig.title"
      [message]="popupConfig.message"
      [type]="popupConfig.type"
      [showCancel]="popupConfig.showCancel ?? false"
      [confirmText]="popupConfig.confirmText ?? 'OK'"
      [cancelText]="popupConfig.cancelText ?? 'Annuler'"
      (closed)="fermerPopup()"
      (confirmed)="confirmerPopup()"
    />
  `
})
export class AppComponent {

  popupVisible = false;

  popupConfig: PopupConfig = {
    title: '',
    message: '',
    type: 'info'
  };

  constructor(private notificationService: NotificationService) {
    this.notificationService.popup$.subscribe(config => {
      this.popupConfig = config;
      this.popupVisible = true;
    });
  }

  fermerPopup(): void {
    this.popupVisible = false;
  }

  confirmerPopup(): void {
    this.popupVisible = false;
  }
}