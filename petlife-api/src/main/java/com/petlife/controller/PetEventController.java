package com.petlife.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.petlife.entity.PetEvent;
import com.petlife.service.PetEventService;

@RestController
@RequestMapping("/events")
@CrossOrigin("*")
public class PetEventController {

    private final PetEventService service;

    public PetEventController(PetEventService service) {
        this.service = service;
    }

    // Listar todos os eventos
    @GetMapping
    public List<PetEvent> findAll() {
        return service.findAll();
    }

    // Buscar evento por ID
    @GetMapping("/{id}")
    public PetEvent findById(@PathVariable Long id) {
        return service.findById(id);
    }

    // Criar evento
    @PostMapping
    public PetEvent save(@RequestBody PetEvent event) {
        return service.save(event);
    }

    // Atualizar evento
    @PutMapping("/{id}")
    public PetEvent update(@PathVariable Long id,
                           @RequestBody PetEvent event) {
        return service.update(id, event);
    }

    // Excluir evento
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}