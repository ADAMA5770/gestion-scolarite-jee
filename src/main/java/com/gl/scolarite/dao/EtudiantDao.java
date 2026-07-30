package com.gl.scolarite.dao;

import com.gl.scolarite.entity.Etudiant;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

@Stateless
@LocalBean
public class EtudiantDao implements GenericDao<Etudiant> {

    @PersistenceContext(unitName = "scolaritePU")
    private EntityManager em;

    @Override
    public Etudiant save(Etudiant entity) {
        em.persist(entity);
        return entity;
    }

    @Override
    public Etudiant findById(Long id) {
        return em.find(Etudiant.class, id);
    }

    public Etudiant findByIdAvecInscriptions(Long id) {
        TypedQuery<Etudiant> query = em.createQuery(
                "SELECT e FROM Etudiant e " +
                        "LEFT JOIN FETCH e.inscriptions " +
                        "WHERE e.id = :id",
                Etudiant.class);
        query.setParameter("id", id);
        return query.getResultStream().findFirst().orElse(null);
    }

    @Override
    public List<Etudiant> findAll() {
        TypedQuery<Etudiant> query = em.createQuery("SELECT e FROM Etudiant e", Etudiant.class);
        return query.getResultList();
    }

    @Override
    public Etudiant update(Etudiant entity) {
        return em.merge(entity);
    }

    @Override
    public void delete(Etudiant entity) {
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    public List<Etudiant> findByNomOrPrenomContaining(String motCle) {
        TypedQuery<Etudiant> query = em.createQuery(
                "SELECT e FROM Etudiant e " +
                        "WHERE LOWER(e.nom) LIKE LOWER(CONCAT('%', :motCle, '%')) " +
                        "OR LOWER(e.prenom) LIKE LOWER(CONCAT('%', :motCle, '%'))",
                Etudiant.class);
        query.setParameter("motCle", motCle);
        return query.getResultList();
    }

    public Optional<Etudiant> findByMatricule(String matricule) {
        TypedQuery<Etudiant> query = em.createQuery(
                "SELECT e FROM Etudiant e WHERE e.matricule = :matricule",
                Etudiant.class);
        query.setParameter("matricule", matricule);
        try {
            return Optional.of(query.getSingleResult());
        } catch (NoResultException ex) {
            return Optional.empty();
        }
    }
}
