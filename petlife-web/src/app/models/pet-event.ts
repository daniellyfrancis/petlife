import { Pet } from './pet';

export interface PetEvent {
  id: number;
  title: string;
  description: string;
  type: string;
  eventDate: string;
  pet: Pet;
}
