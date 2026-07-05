import { TestBed } from '@angular/core/testing';

import { PetEvent } from './pet-event';

describe('PetEvent', () => {
  let service: PetEvent;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(PetEvent);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
