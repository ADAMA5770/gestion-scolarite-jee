package com.gl.scolarite.service;

import com.gl.scolarite.dao.CoursDao;
import com.gl.scolarite.dao.EtudiantDao;
import com.gl.scolarite.dao.InscriptionDao;
import com.gl.scolarite.dto.Mention;
import com.gl.scolarite.dto.ResultatAnnuel;
import com.gl.scolarite.entity.Cours;
import com.gl.scolarite.entity.Etudiant;
import com.gl.scolarite.entity.Inscription;
import com.gl.scolarite.exception.InscriptionDupliqueeException;
import com.gl.scolarite.exception.NoteInvalideException;
import com.gl.scolarite.interceptor.Audited;
import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;

import java.time.LocalDate;
import java.util.List;

@Stateless
public class ScolariteService {

    @EJB
    private EtudiantDao etudiantDao;

    @EJB
    private CoursDao coursDao;

    @EJB
    private InscriptionDao inscriptionDao;

    @Audited
    public Inscription inscrireEtudiant(Long etudiantId, Long coursId, String annee)
            throws InscriptionDupliqueeException {

        Etudiant etudiant = etudiantDao.findById(etudiantId);
        if (etudiant == null) {
            throw new EJBException("Etudiant introuvable : id=" + etudiantId);
        }

        Cours cours = coursDao.findById(coursId);
        if (cours == null) {
            throw new EJBException("Cours introuvable : id=" + coursId);
        }

        List<Inscription> inscriptionsAnnee = inscriptionDao.findByEtudiantAndAnnee(etudiantId, annee);
        boolean dejaInscrit = inscriptionsAnnee.stream()
                .anyMatch(i -> i.getCours() != null && coursId.equals(i.getCours().getId()));
        if (dejaInscrit) {
            throw new InscriptionDupliqueeException(
                    "L'étudiant " + etudiantId + " est déjà inscrit au cours " + coursId
                            + " pour l'année " + annee + ".");
        }

        Inscription inscription = new Inscription(annee, LocalDate.now(), etudiant, cours);
        return inscriptionDao.save(inscription);
    }

    @Audited
    public void enregistrerNote(Long inscriptionId, double note) throws NoteInvalideException {
        if (note < 0 || note > 20) {
            throw new NoteInvalideException(
                    "Note invalide : " + note + ". Elle doit être comprise entre 0 et 20.");
        }

        Inscription inscription = inscriptionDao.findById(inscriptionId);
        if (inscription == null) {
            throw new EJBException("Inscription introuvable : id=" + inscriptionId);
        }

        inscription.setNote(note);
        inscriptionDao.update(inscription);
    }

    public ResultatAnnuel calculerMoyennePondere(Long etudiantId, String annee) {
        List<Object[]> resultats =
                inscriptionDao.calculerMoyennePondereeParEtudiantEtAnnee(etudiantId, annee);

        double moyenne = 0.0;
        if (resultats != null && !resultats.isEmpty()) {
            Object[] ligne = resultats.get(0);
            Double sommePonderee = (Double) ligne[0];
            Long sommeCoefficients = (Long) ligne[1];
            if (sommePonderee != null && sommeCoefficients != null && sommeCoefficients != 0L) {
                moyenne = sommePonderee / sommeCoefficients;
            }
        }

        Mention mention = determinerMention(moyenne);
        return new ResultatAnnuel(etudiantId, annee, moyenne, mention.name());
    }

    private Mention determinerMention(double moyenne) {
        if (moyenne >= 10) {
            return Mention.ADMIS;
        }
        if (moyenne >= 8) {
            return Mention.RATTRAPAGE;
        }
        return Mention.AJOURNE;
    }
}
