import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class InteractionService {

  private apiUrl = 'http://localhost:8080/api/interactions';

  constructor(private http: HttpClient) {}

  ajouterFavori(studentId: number, formationId: number): Observable<any> {
    return this.http.post(this.apiUrl, {
      studentId: studentId,
      formationId: formationId,
      type: 'FAVORITE'
    });
  }

  getFavoris(studentId: number): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.apiUrl}/student/${studentId}/favorites`
    );
  }

  supprimerFavori(interactionId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${interactionId}`);
  }

  getAllInteractions(): Observable<any[]> {
    return this.http.get<any[]>(this.apiUrl);
  }
}