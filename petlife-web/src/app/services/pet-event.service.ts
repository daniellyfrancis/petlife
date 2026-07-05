import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { PetEvent } from '../models/pet-event';

@Injectable({
  providedIn: 'root'
})
export class PetEventService {

  private apiUrl = 'http://localhost:8080/events';

  constructor(private http: HttpClient) {}

  findAll(): Observable<PetEvent[]> {
    return this.http.get<PetEvent[]>(this.apiUrl);
  }
}
