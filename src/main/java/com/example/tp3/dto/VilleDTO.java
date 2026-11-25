package com.example.tp3.dto;

import com.example.tp3.entities.Departement;


public class VilleDTO {
    private Integer id;
    private String nom;
    private int population;
    private Departement departement;

    public VilleDTO(){}

    public VilleDTO(String nom, int population) {
        this.nom = nom;
        this.population = population;
    }
    
    public VilleDTO(Integer id, String nom, int population, Departement departement) {
        this.id = id;
        this.nom = nom;
        this.population = population;
        this.departement = departement;
    }
    
    public Integer getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public int getPopulation() {
        return this.population;
    }
    
    public void setPopulation(int population) {
        this.population = population;
    }
    
    public Departement getDepartement() {
        return this.departement;
    }
    
    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    @Override 
    public String toString() {
        return this.nom + " :" + this.population;
    }
}
