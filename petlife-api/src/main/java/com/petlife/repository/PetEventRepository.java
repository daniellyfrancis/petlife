package com.petlife.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petlife.entity.PetEvent;

public interface PetEventRepository extends JpaRepository<PetEvent, Long> {

}