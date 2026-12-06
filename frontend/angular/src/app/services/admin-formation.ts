
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Formation } from './formation';

@Injectable({
  providedIn: 'root'
})
export class AdminFormationService {

  private apiUrl = 'http://localhost:8080/api/formations';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Formation[]> {
    return this.http.get<Formation[]>(this.apiUrl);
  }

  ajouter(formation: Formation): Observable<Formation> {
    return this.http.post<Formation>(this.apiUrl, formation);
  }

  modifier(id: number, formation: Formation): Observable<Formation> {
    return this.http.put<Formation>(`${this.apiUrl}/${id}`, formation);
  }

  supprimer(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  // Importer un fichier CSV
  importerCSV(file: File): Observable<Formation[]> {
    const formData = new FormData();
    formData.append('file', file);

    return this.http.post<Formation[]>(
      `${this.apiUrl}/import/csv`,
      formData
    );
  }

  // Importer un fichier JSON
  importerJSON(file: File): Observable<Formation[]> {
    const formData = new FormData();
    formData.append('file', file);

    return this.http.post<Formation[]>(
      `${this.apiUrl}/import/json`,
      formData
    );
  }

  // Importer une image pour une formation
  uploadImage(id: number, file: File): Observable<Formation> {
    const formData = new FormData();
    formData.append('file', file);

    return this.http.post<Formation>(
      `${this.apiUrl}/${id}/image`,
      formData
    );
  }
}
