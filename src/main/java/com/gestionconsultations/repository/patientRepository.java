package com.gestionconsultations.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gestionconsultations.Entity.Patient;

public interface patientRepository extends JpaRepository<Patient, Long> {
    // Optional<Patient> findById(Long id);
 }
