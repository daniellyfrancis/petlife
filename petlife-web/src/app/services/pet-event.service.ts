import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { PetEvent } from '../models/pet-event';


@Injectable({
  providedIn: 'root'
})
export class PetEventService {


  private apiUrl = 'https://petlife-jgcx.onrender.com/events';


  constructor(
    private http: HttpClient
  ) {}



  findAll(): Observable<PetEvent[]> {

    return this.http.get<PetEvent[]>(
      this.apiUrl
    );

  }



  create(event:any): Observable<PetEvent> {

    return this.http.post<PetEvent>(
      this.apiUrl,
      event
    );

  }



  delete(id:number): Observable<void> {

    return this.http.delete<void>(
      `${this.apiUrl}/${id}`
    );

  }


}
