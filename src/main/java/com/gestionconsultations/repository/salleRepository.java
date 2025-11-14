package com.gestionconsultations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gestionconsultations.Entity.Salle;


public interface salleRepository extends JpaRepository<Salle, Long> { 
    // Optional<Salle> findById(Long id);
}
