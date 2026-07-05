package com.petlife.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petlife.entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {

}