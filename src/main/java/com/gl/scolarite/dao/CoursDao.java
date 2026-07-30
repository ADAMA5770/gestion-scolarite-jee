package com.gl.scolarite.dao;

import com.gl.scolarite.entity.Cours;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;

@Stateless
@LocalBean
public class CoursDao implements GenericDao<Cours> {

    @PersistenceContext(unitName = "scolaritePU")
    private EntityManager em;

    @Override
    public Cours save(Cours entity) {
        em.persist(entity);
        return entity;
    }

    @Override
    public Cours findById(Long id) {
        return em.find(Cours.class, id);
    }

    @Override
    public List<Cours> findAll() {
        TypedQuery<Cours> query = em.createQuery("SELECT c FROM Cours c", Cours.class);
        return query.getResultList();
    }

    @Override
    public Cours update(Cours entity) {
        return em.merge(entity);
    }

    @Override
    public void delete(Cours entity) {
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    public List<Cours> findCoursAvecInscriptionsPourAnnee(String annee) {
        TypedQuery<Cours> query = em.createQuery(
                "SELECT DISTINCT c FROM Cours c " +
                        "JOIN FETCH c.inscriptions i " +
                        "WHERE i.annee = :annee",
                Cours.class);
        query.setParameter("annee", annee);
        return query.getResultList();
    }
}
