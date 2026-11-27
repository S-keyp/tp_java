package com.example.tp3.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.tp3.entities.Utilisateur;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class UtilisateurDAO {
    @PersistenceContext
    private EntityManager em;

    public List<Utilisateur> getUtilisateurs() {
        TypedQuery<Utilisateur> query = em.createQuery("SELECT v FROM Utilisateur v", Utilisateur.class);

        return query.getResultList();
    }

    public Utilisateur getUtilisateurById(Integer id) {
        TypedQuery<Utilisateur> query = em.createQuery("SELECT v FROM Utilisateur v WHERE v.id=:idUtilisateur",
                Utilisateur.class);
        query.setParameter("idUtilisateur", id);
        return query.getSingleResult();
    }

    public List<Utilisateur> createUtilisateur(Utilisateur utilisateur) {
        em.persist(utilisateur);
        return getUtilisateurs();
    }

    public List<Utilisateur> deleteUtilisateur(int id) {
        Utilisateur existingUtilisateur = getUtilisateurById(id);
        em.remove(existingUtilisateur);
        return getUtilisateurs();
    }
}
