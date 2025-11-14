package com.gestionconsultations.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gestionconsultations.Entity.Medicament;

public interface medicamentRepository extends JpaRepository<Medicament, Long> { }
