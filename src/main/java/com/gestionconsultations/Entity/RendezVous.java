package com.gestionconsultations.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Medecin medecin;

    @ManyToOne
    private Salle salle;

    private String dateRdv;

    private String heureDebut;

    private String heureFin;

    private String motifConsultation;

    private String statut;

    // Getters & Setters
    public Long getId() {
        return this.id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Salle getSalle() {
        return this.salle;
    }
    public void setSalle(Salle salle) {
        this.salle = salle;
    }
    public Patient getPatient() {
        return this.patient;
    }
    public void setPatient(Patient p) {
        this.patient = p;
    }
    public Medecin getMedecin() {
        return this.medecin;
    }
    public void setMedecin(Medecin M) {
        this.medecin = M;
    }
    public String getDateRdv() {
        return this.dateRdv;
    }
    public void setDateRdv(String dateRdv) {
        this.dateRdv = dateRdv;
    }
    public String getHeureDebut() {
        return this.heureDebut;
    }
    public void setHeureDebut(String heureDebut) {
        this.heureDebut = heureDebut;
    }
    public String getheureFin() {
        return this.heureFin;
    }
    public void setHeureFin(String heureFin) {
        this.heureFin = heureFin;
    }
    public String getMotifConsultation() {
        return this.motifConsultation;
    }
    public void setMotifConsultation(String motifConsultation) {
        this.motifConsultation = motifConsultation;
    }
    public String getStatut() {
        return this.statut;
    }
    public void setStatut(String statut) {
        this.statut = statut;
    }



}

