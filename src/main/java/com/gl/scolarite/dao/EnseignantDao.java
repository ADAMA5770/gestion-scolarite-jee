package com.gl.scolarite.dao;

import com.gl.scolarite.entity.Enseignant;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;

@Stateless
@LocalBean
public class EnseignantDao implements GenericDao<Enseignant> {

    @PersistenceContext(unitName = "scolaritePU")
    private EntityManager em;

    @Override
    public Enseignant save(Enseignant entity) {
        em.persist(entity);
        return entity;
    }

    @Override
    public Enseignant findById(Long id) {
        return em.find(Enseignant.class, id);
    }

    @Override
    public List<Enseignant> findAll() {
        TypedQuery<Enseignant> query = em.createQuery("SELECT e FROM Enseignant e", Enseignant.class);
        return query.getResultList();
    }

    @Override
    public Enseignant update(Enseignant entity) {
        return em.merge(entity);
    }

    @Override
    public void delete(Enseignant entity) {
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }
}
