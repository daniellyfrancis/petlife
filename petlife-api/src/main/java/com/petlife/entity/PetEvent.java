package com.petlife.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "pet_events")
public class PetEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private LocalDate eventDate;

    @ManyToOne
    @JoinColumn(name = "pet_id")
    private Pet pet;

    public PetEvent() {
    }

    public PetEvent(Long id, String title, String description, String type, LocalDate eventDate, Pet pet) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.type = type;
        this.eventDate = eventDate;
        this.pet = pet;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

}