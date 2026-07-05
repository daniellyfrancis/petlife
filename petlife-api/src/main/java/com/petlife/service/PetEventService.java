package com.petlife.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.petlife.entity.PetEvent;
import com.petlife.repository.PetEventRepository;

@Service
public class PetEventService {

    private final PetEventRepository repository;

    public PetEventService(PetEventRepository repository) {
        this.repository = repository;
    }

    /**
     * Lista todos os eventos.
     */
    public List<PetEvent> findAll() {
        return repository.findAll();
    }

    /**
     * Busca um evento pelo ID.
     */
    public PetEvent findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Cadastra um novo evento.
     */
    public PetEvent save(PetEvent event) {
        return repository.save(event);
    }

    /**
     * Atualiza um evento.
     */
    public PetEvent update(Long id, PetEvent event) {

        PetEvent existingEvent = repository.findById(id).orElse(null);

        if (existingEvent == null) {
            return null;
        }

        existingEvent.setTitle(event.getTitle());
        existingEvent.setDescription(event.getDescription());
        existingEvent.setType(event.getType());
        existingEvent.setEventDate(event.getEventDate());
        existingEvent.setPet(event.getPet());

        return repository.save(existingEvent);
    }

    /**
     * Exclui um evento.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }

}