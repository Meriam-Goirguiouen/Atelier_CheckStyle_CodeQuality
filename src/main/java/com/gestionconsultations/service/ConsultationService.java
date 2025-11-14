package com.gestionconsultations.service;

import com.gestionconsultations.Entity.RendezVous;
import java.util.List;

public interface ConsultationService {

    RendezVous save(RendezVous rendezVous);

    List<RendezVous> findAll();
}
