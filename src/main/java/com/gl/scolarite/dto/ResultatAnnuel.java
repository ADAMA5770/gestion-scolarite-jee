package com.gl.scolarite.dto;

public class ResultatAnnuel {

    private Long etudiantId;
    private String annee;
    private double moyenne;
    private String mention;

    public ResultatAnnuel(Long etudiantId, String annee, double moyenne, String mention) {
        this.etudiantId = etudiantId;
        this.annee = annee;
        this.moyenne = moyenne;
        this.mention = mention;
    }

    public Long getEtudiantId() {
        return etudiantId;
    }

    public void setEtudiantId(Long etudiantId) {
        this.etudiantId = etudiantId;
    }

    public String getAnnee() {
        return annee;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }

    public String getMention() {
        return mention;
    }

    public void setMention(String mention) {
        this.mention = mention;
    }
}
