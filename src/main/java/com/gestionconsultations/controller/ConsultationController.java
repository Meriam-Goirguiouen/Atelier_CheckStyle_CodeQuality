package com.gestionconsultations.controller;

import java.util.ArrayList;
import java.util.List;
import com.gestionconsultations.Entity.Patient;
import com.gestionconsultations.Entity.Medecin;
import com.gestionconsultations.Entity.Salle;
import com.gestionconsultations.Entity.RendezVous;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.gestionconsultations.repository.patientRepository;
import com.gestionconsultations.repository.medecinRepository;
import com.gestionconsultations.repository.salleRepository;
import com.gestionconsultations.repository.rendezVousRepository;
import com.gestionconsultations.service.ConsultationService;
import com.gestionconsultations.constants.ConsultationConstants;
import com.gestionconsultations.dto.RendezVousRequest;

/**
 * Contrôleur pour la gestion des consultations.
 */
@RestController
@RequestMapping("/api")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;
    @Autowired
    private patientRepository patientRepository;

    @Autowired
    private medecinRepository medecinRepository;

    @Autowired
    private salleRepository salleRepository;
     @Autowired
    private ConsultationConstants constante;

    private static final int MAX_SIZE_LIMIT = 100;
    @PostMapping("/rendezvous")
    public RendezVous creerRendezVous(@RequestBody RendezVousRequest request) {

    if (request.getPatientId() == null || request.getMedecinId() == null) {
        return null;
    }
         try {
        Patient patient = patientRepository.findById(request.getPatientId()).orElse(null);
        Medecin medecin = medecinRepository.findById(request.getMedecinId()).orElse(null);
        Salle salle = salleRepository.findById(request.getSalleId()).orElse(null);

        if (patient != null && medecin != null && salle != null) {
            RendezVous rdv = new RendezVous();
            rdv.setPatient(patient);
            rdv.setMedecin(medecin);
            rdv.setSalle(salle);
            rdv.setDateRdv(request.getDate());
            rdv.setHeureDebut(request.getHeureDebut());
            rdv.setHeureFin(request.getHeureFin());
            rdv.setMotifConsultation(request.getMotif());

            return consultationService.save(rdv);
        }
    } catch (RuntimeException ex) {
        ex.printStackTrace();
    }

    return null;
    }

    /**
     * Retourne les rendez-vous d'un médecin.
     *
     * @param id identifiant du médecin
     * @return liste des rendez-vous
     */
    @Autowired
    private rendezVousRepository rendezVousRepository;

    @PostMapping
    public RendezVous add(@RequestBody RendezVous rdv) {
        return rendezVousRepository.save(rdv);
    }

    @GetMapping
    public List<RendezVous> getAll() {
        return rendezVousRepository.findAll();
    }
    @GetMapping("/rendezvous/medecin")
    public List<RendezVous> getRendezVousByMedecin(@RequestParam Long id) {
        List<RendezVous> result = new ArrayList<>();

        for (RendezVous rdv : consultationService.findAll()) {
            if (rdv.getMedecin().getId().equals(id)
                && rdv.getDateRdv() != null
                && constante.STATUT_PLANIFIE.equals(rdv.getStatut())) {

                result.add(rdv);
            }
        }
        return result;
    }
}
