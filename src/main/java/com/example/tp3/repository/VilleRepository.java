package com.example.tp3.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.example.tp3.entities.Ville;

public interface VilleRepository extends CrudRepository<Ville, Integer> {
    Ville findByNom(String nom);

    @Override
    List<Ville> findAll();
}
