import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Pet } from '../models/pet';


@Injectable({
  providedIn: 'root'
})
export class PetService {


  private apiUrl = 'https://petlife-jgcx.onrender.com/pets';;


  constructor(
    private http: HttpClient
  ) {}



  findAll(): Observable<Pet[]> {

    return this.http.get<Pet[]>(
      this.apiUrl
    );

  }



  update(
    id:number,
    pet:Pet
  ): Observable<Pet> {

    return this.http.put<Pet>(
      `${this.apiUrl}/${id}`,
      pet
    );

  }


}
