package com.gestionconsultations.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gestionconsultations.Entity.RendezVous;


public interface rendezVousRepository extends JpaRepository<RendezVous, Long> { 
    //List<RendezVous> findAll();
}

