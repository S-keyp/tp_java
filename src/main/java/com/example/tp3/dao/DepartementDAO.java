package com.example.tp3.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.tp3.entities.Departement;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class DepartementDAO {
    @PersistenceContext
    private EntityManager em;

    public List<Departement> getVilles() {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v", Departement.class);

        return query.getResultList();
    }

    public Departement getVilleById(Integer id) {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v WHERE v.id=:idVille",
                Departement.class);
        query.setParameter("idVille", id);
        return query.getSingleResult();
    }

    public List<Departement> getVilleNameLike(String prefix) {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v WHERE v.nom LIKE '%prefix'",
                Departement.class);
        query.setParameter("prefix", prefix);
        return query.getResultList();
    }

    public List<Departement> getVillePopMin(int min) {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v WHERE v.population > :min",
                Departement.class);
        query.setParameter("min", min);
        return query.getResultList();
    }

    public List<Departement> getVillePopMinPopMax(int min, int max) {
        TypedQuery<Departement> query = em
                .createQuery("SELECT v FROM Departement v WHERE v.population > :min AND v.population < :max",
                        Departement.class);
        query.setParameter("min", min);
        query.setParameter("max", max);
        return query.getResultList();
    }

    public List<Departement> createVille(Departement departement) {
        em.persist(departement);
        return getVilles();
    }

    public List<Departement> modifyVille(int id, Departement departement) {
        Departement existingVille = getVilleById(id);
        existingVille.setNom(departement.getNom());
        existingVille.setCode(departement.getCode());
        em.persist(existingVille);
        return getVilles();
    }

    public List<Departement> deleteVille(int id) {
        Departement existingVille = getVilleById(id);
        em.remove(existingVille);
        return getVilles();
    }
}
