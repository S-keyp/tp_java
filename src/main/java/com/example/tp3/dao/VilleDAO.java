package com.example.tp3.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.tp3.entities.Ville;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository 
public class VilleDAO {
    @PersistenceContext 
    private EntityManager em;

    public List<Ville> getVilles() {
        TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v", Ville.class);
        
        return query.getResultList();
    }
    
    public Ville getVilleById(Integer id) {
        TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v WHERE v.id=:idVille", Ville.class);
        query.setParameter("idVille", id);
        return query.getSingleResult();
    }
    
    public List<Ville> getVilleNameLike(String prefix) {
        TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v WHERE v.nom LIKE '%prefix'", Ville.class);
        query.setParameter("prefix", prefix);
        return query.getResultList();
    }
    
    public List<Ville> getVillePopMin(int min) {
        TypedQuery<Ville> query = em.createQuery("SELECT v FROM Ville v WHERE v.population > :min", Ville.class);
        query.setParameter("min", min);
        return query.getResultList();
    }
    
    public List<Ville> getVillePopMinPopMax(int min, int max) {
        TypedQuery<Ville> query = em
                .createQuery("SELECT v FROM Ville v WHERE v.population > :min AND v.population < :max", Ville.class);
        query.setParameter("min", min);
        query.setParameter("max", max);
        return query.getResultList();
    }
    
    public List<Ville> createVille(Ville ville) {
        em.persist(ville);
        return getVilles();
    }
    
    public List<Ville> modifyVille(int id, Ville ville) {
        Ville existingVille = getVilleById(id);
        existingVille.setNom(ville.getNom());
        existingVille.setPopulation(ville.getPopulation());
        em.persist(existingVille);
        return getVilles();
    }
    
    public List<Ville> deleteVille(int id) {
        Ville existingVille = getVilleById(id);
        em.remove(existingVille);
        return getVilles();
    }
}
