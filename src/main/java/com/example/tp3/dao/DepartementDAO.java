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

    public List<Departement> getDepartements() {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v", Departement.class);

        return query.getResultList();
    }

    public Departement getDepartementById(Integer id) {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v WHERE v.id=:idDepartement",
                Departement.class);
        query.setParameter("idDepartement", id);
        return query.getSingleResult();
    }

    public List<Departement> getDepartementNameLike(String prefix) {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v WHERE v.nom LIKE '%prefix'",
                Departement.class);
        query.setParameter("prefix", prefix);
        return query.getResultList();
    }

    public List<Departement> getDepartementPopMin(int min) {
        TypedQuery<Departement> query = em.createQuery("SELECT v FROM Departement v WHERE v.population > :min",
                Departement.class);
        query.setParameter("min", min);
        return query.getResultList();
    }

    public List<Departement> getDepartementPopMinPopMax(int min, int max) {
        TypedQuery<Departement> query = em
                .createQuery("SELECT v FROM Departement v WHERE v.population > :min AND v.population < :max",
                        Departement.class);
        query.setParameter("min", min);
        query.setParameter("max", max);
        return query.getResultList();
    }

    public List<Departement> createDepartement(Departement departement) {
        em.persist(departement);
        return getDepartements();
    }

    public List<Departement> modifyDepartement(int id, Departement departement) {
        Departement existingDepartement = getDepartementById(id);
        existingDepartement.setNom(departement.getNom());
        existingDepartement.setCode(departement.getCode());
        em.persist(existingDepartement);
        return getDepartements();
    }

    public List<Departement> deleteDepartement(int id) {
        Departement existingDepartement = getDepartementById(id);
        em.remove(existingDepartement);
        return getDepartements();
    }
}
