package com.gl.scolarite.dao;

import com.gl.scolarite.entity.Inscription;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;

@Stateless
@LocalBean
public class InscriptionDao implements GenericDao<Inscription> {

    @PersistenceContext(unitName = "scolaritePU")
    private EntityManager em;

    @Override
    public Inscription save(Inscription entity) {
        em.persist(entity);
        return entity;
    }

    @Override
    public Inscription findById(Long id) {
        return em.find(Inscription.class, id);
    }

    @Override
    public List<Inscription> findAll() {
        TypedQuery<Inscription> query = em.createQuery("SELECT i FROM Inscription i", Inscription.class);
        return query.getResultList();
    }

    @Override
    public Inscription update(Inscription entity) {
        return em.merge(entity);
    }

    @Override
    public void delete(Inscription entity) {
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    public List<Inscription> findByEtudiantAndAnnee(Long etudiantId, String annee) {
        TypedQuery<Inscription> query = em.createQuery(
                "SELECT i FROM Inscription i " +
                        "WHERE i.etudiant.id = :etudiantId AND i.annee = :annee",
                Inscription.class);
        query.setParameter("etudiantId", etudiantId);
        query.setParameter("annee", annee);
        return query.getResultList();
    }

    public List<Object[]> calculerMoyennePondereeParEtudiantEtAnnee(Long etudiantId, String annee) {
        TypedQuery<Object[]> query = em.createQuery(
                "SELECT SUM(i.note * c.coefficient), SUM(c.coefficient) " +
                        "FROM Inscription i JOIN i.cours c " +
                        "WHERE i.etudiant.id = :etudiantId " +
                        "AND i.annee = :annee " +
                        "AND i.note IS NOT NULL",
                Object[].class);
        query.setParameter("etudiantId", etudiantId);
        query.setParameter("annee", annee);
        return query.getResultList();
    }
}
