package com.gestionconsultations.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gestionconsultations.Entity.Medecin;

public interface medecinRepository extends JpaRepository<Medecin, Long> {
    // Optional<Medecin> findById(Long id);
 }
