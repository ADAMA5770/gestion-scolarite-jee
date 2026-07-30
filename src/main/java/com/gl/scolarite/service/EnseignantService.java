package com.gl.scolarite.service;

import com.gl.scolarite.dao.CoursDao;
import com.gl.scolarite.dao.EnseignantDao;
import com.gl.scolarite.entity.Cours;
import com.gl.scolarite.entity.Enseignant;
import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;

@Stateless
public class EnseignantService {

    @EJB
    private EnseignantDao enseignantDao;

    @EJB
    private CoursDao coursDao;

    public void affecterEnseignantACours(Long enseignantId, Long coursId) {
        Enseignant enseignant = enseignantDao.findById(enseignantId);
        if (enseignant == null) {
            throw new EJBException("Enseignant introuvable : id=" + enseignantId);
        }

        Cours cours = coursDao.findById(coursId);
        if (cours == null) {
            throw new EJBException("Cours introuvable : id=" + coursId);
        }

        if (!cours.getEnseignants().contains(enseignant)) {
            cours.getEnseignants().add(enseignant);
        }
        if (!enseignant.getCours().contains(cours)) {
            enseignant.getCours().add(cours);
        }

        coursDao.update(cours);
    }
}
