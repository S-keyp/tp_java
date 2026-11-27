package com.example.tp3.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.example.tp3.entities.Utilisateur;

public interface UtilisateurRepository extends CrudRepository<Utilisateur, Integer> {
    List<Utilisateur> findAll();

    Utilisateur findByUsername(String name);
}
