package com.gestionconsultations.dto;

public class RendezVousRequest {

    private Long patientId;
    private Long medecinId;
    private Long salleId;
    private String date;
    private String heureDebut;
    private String heureFin;
    private String motif;

    // --- GETTERS ---
    public Long getPatientId() {
        return patientId;
    }

    public Long getMedecinId() {
        return medecinId;
    }

    public Long getSalleId() {
        return salleId;
    }

    public String getDate() {
        return date;
    }

    public String getHeureDebut() {
        return heureDebut;
    }

    public String getHeureFin() {
        return heureFin;
    }

    public String getMotif() {
        return motif;
    }

    // --- SETTERS ---
    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public void setMedecinId(Long medecinId) {
        this.medecinId = medecinId;
    }

    public void setSalleId(Long salleId) {
        this.salleId = salleId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setHeureDebut(String heureDebut) {
        this.heureDebut = heureDebut;
    }

    public void setHeureFin(String heureFin) {
        this.heureFin = heureFin;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }
}


