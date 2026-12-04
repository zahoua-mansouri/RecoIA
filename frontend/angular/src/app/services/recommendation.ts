import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface RecommendedFormation {
  formationId: number;
  title: string;
  category: string;
  level: string;
  score: number;
  reason: string;
}

export interface RecommendationResponse {
  studentId: number;
  generatedAt: string;
  recommendations: RecommendedFormation[];
}

export interface RecommendationRequest {
  academicLevel: string;
  interests: string[];
  preferredFormat: string;
}

@Injectable({
  providedIn: 'root'
})
export class RecommendationService {

  private apiUrl = 'http://localhost:8080/api/recommendations';

  constructor(private http: HttpClient) {}

  getRecommendations(
    studentId: number,
    request: RecommendationRequest
  ): Observable<RecommendationResponse> {

    return this.http.post<RecommendationResponse>(
      `${this.apiUrl}/${studentId}`,
      request
    );
  }
}