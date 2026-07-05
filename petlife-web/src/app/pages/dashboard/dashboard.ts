import { Component, OnInit, signal } from '@angular/core';

import { PetService } from '../../services/pet.service';
import { Pet } from '../../models/pet';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss'
})
export class Dashboard implements OnInit {

  pets = signal<Pet[]>([]);

  constructor(
    private petService: PetService
  ) {}

  ngOnInit() {
    this.petService.findAll()
      .subscribe({
        next: (data) => {
          console.log('PETS RECEBIDOS:', data);
          this.pets.set(data);
        },
        error: (error) => {
          console.log('ERRO:', error);
        }
      });
  }
}
