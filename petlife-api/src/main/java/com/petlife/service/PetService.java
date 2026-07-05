package com.petlife.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.petlife.entity.Pet;
import com.petlife.repository.PetRepository;

@Service
public class PetService {

    private final PetRepository repository;

    public PetService(PetRepository repository) {
        this.repository = repository;
    }

    /**
     * Lista todos os pets.
     */
    public List<Pet> findAll() {
        return repository.findAll();
    }

    /**
     * Busca um pet pelo ID.
     */
    public Pet findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Cadastra um novo pet.
     */
    public Pet save(Pet pet) {
        return repository.save(pet);
    }

    /**
     * Atualiza um pet existente.
     */
    public Pet update(Long id, Pet pet) {

        Pet existingPet = repository.findById(id).orElse(null);

        if (existingPet == null) {
            return null;
        }

        existingPet.setName(pet.getName());
        existingPet.setSpecies(pet.getSpecies());
        existingPet.setBreed(pet.getBreed());
        existingPet.setSex(pet.getSex());
        existingPet.setColor(pet.getColor());
        existingPet.setCoatType(pet.getCoatType());
        existingPet.setWeight(pet.getWeight());
        existingPet.setBirthDate(pet.getBirthDate());

        return repository.save(existingPet);
    }

    /**
     * Exclui um pet pelo ID.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}