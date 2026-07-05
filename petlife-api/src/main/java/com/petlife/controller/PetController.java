package com.petlife.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.petlife.entity.Pet;
import com.petlife.service.PetService;

@RestController
@RequestMapping("/pets")
@CrossOrigin("*")
public class PetController {

    private final PetService service;

    public PetController(PetService service) {
        this.service = service;
    }

    // Listar todos os pets
    @GetMapping
    public List<Pet> findAll() {
        return service.findAll();
    }

    // Buscar um pet por ID
    @GetMapping("/{id}")
    public Pet findById(@PathVariable Long id) {
        return service.findById(id);
    }

    // Cadastrar um pet
    @PostMapping
    public Pet save(@RequestBody Pet pet) {
        return service.save(pet);
    }

    // Atualizar um pet
    @PutMapping("/{id}")
    public Pet update(@PathVariable Long id, @RequestBody Pet pet) {
        return service.update(id, pet);
    }

    // Excluir um pet
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}