package com.gl.scolarite.bean;

import com.gl.scolarite.dao.CoursDao;
import com.gl.scolarite.dao.EtudiantDao;
import com.gl.scolarite.entity.Cours;
import com.gl.scolarite.entity.Etudiant;
import com.gl.scolarite.exception.InscriptionDupliqueeException;
import com.gl.scolarite.exception.NoteInvalideException;
import com.gl.scolarite.service.ScolariteService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class EtudiantBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private EtudiantDao etudiantDao;

    @Inject
    private CoursDao coursDao;

    @Inject
    private ScolariteService scolariteService;

    private List<Etudiant> etudiants = new ArrayList<>();

    private Etudiant etudiantCourant = new Etudiant();

    private Etudiant etudiantSelectionne;

    private List<Cours> coursDisponibles = new ArrayList<>();

    private Long coursIdChoisi;

    private String anneeChoisie;

    private Long inscriptionIdPourNote;

    private Double noteSaisie;

    @PostConstruct
    public void init() {
        etudiants = etudiantDao.findAll();
        coursDisponibles = coursDao.findAll();
    }

    public String creerEtudiant() {
        etudiantDao.save(etudiantCourant);

        FacesContext context = FacesContext.getCurrentInstance();
        context.getExternalContext().getFlash().setKeepMessages(true);
        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Étudiant créé avec succès.",
                "L'étudiant " + etudiantCourant.getNom() + " " + etudiantCourant.getPrenom()
                        + " a été enregistré."));

        etudiantCourant = new Etudiant();
        return "etudiants?faces-redirect=true";
    }

    public void chargerEtudiant(Long id) {
        etudiantSelectionne = etudiantDao.findByIdAvecInscriptions(id);
    }

    public String inscrire() {
        try {
            scolariteService.inscrireEtudiant(etudiantSelectionne.getId(), coursIdChoisi, anneeChoisie);
        } catch (InscriptionDupliqueeException e) {
            ajouterErreur("Inscription impossible", e.getMessage());
            return null;
        }

        ajouterInfo("Inscription enregistrée", "L'étudiant a été inscrit au cours sélectionné.");
        chargerEtudiant(etudiantSelectionne.getId());
        coursIdChoisi = null;
        return null;
    }

    public String enregistrerNote() {
        try {
            scolariteService.enregistrerNote(inscriptionIdPourNote, noteSaisie);
        } catch (NoteInvalideException e) {
            ajouterErreur("Note invalide", e.getMessage());
            return null;
        }

        ajouterInfo("Note enregistrée", "La note " + noteSaisie + " a été enregistrée.");
        if (etudiantSelectionne != null) {
            chargerEtudiant(etudiantSelectionne.getId());
        }
        inscriptionIdPourNote = null;
        noteSaisie = null;
        return null;
    }

    private void ajouterInfo(String resume, String detail) {
        FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, resume, detail));
    }

    private void ajouterErreur(String resume, String detail) {
        FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, resume, detail));
    }

    public List<Etudiant> getEtudiants() {
        return etudiants;
    }

    public void setEtudiants(List<Etudiant> etudiants) {
        this.etudiants = etudiants;
    }

    public Etudiant getEtudiantCourant() {
        return etudiantCourant;
    }

    public void setEtudiantCourant(Etudiant etudiantCourant) {
        this.etudiantCourant = etudiantCourant;
    }

    public Etudiant getEtudiantSelectionne() {
        return etudiantSelectionne;
    }

    public void setEtudiantSelectionne(Etudiant etudiantSelectionne) {
        this.etudiantSelectionne = etudiantSelectionne;
    }

    public List<Cours> getCoursDisponibles() {
        return coursDisponibles;
    }

    public void setCoursDisponibles(List<Cours> coursDisponibles) {
        this.coursDisponibles = coursDisponibles;
    }

    public Long getCoursIdChoisi() {
        return coursIdChoisi;
    }

    public void setCoursIdChoisi(Long coursIdChoisi) {
        this.coursIdChoisi = coursIdChoisi;
    }

    public String getAnneeChoisie() {
        return anneeChoisie;
    }

    public void setAnneeChoisie(String anneeChoisie) {
        this.anneeChoisie = anneeChoisie;
    }

    public Long getInscriptionIdPourNote() {
        return inscriptionIdPourNote;
    }

    public void setInscriptionIdPourNote(Long inscriptionIdPourNote) {
        this.inscriptionIdPourNote = inscriptionIdPourNote;
    }

    public Double getNoteSaisie() {
        return noteSaisie;
    }

    public void setNoteSaisie(Double noteSaisie) {
        this.noteSaisie = noteSaisie;
    }
}
