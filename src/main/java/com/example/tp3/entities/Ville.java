package com.example.tp3.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import tools.jackson.databind.ObjectMapper;

@Entity 
public class Ville {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(min=2)
    private String nom;

    @Min(value=10)
    private int population;

    @ManyToOne
    @JoinColumn(name="departement_id")
    private Departement departement;

    public Ville(){}

    public Ville(String nom, int population) {
        this.nom = nom;
        this.population = population;
    }

    public Ville(Integer id, String nom, int population) {
        this.id = id;
        this.nom = nom;
        this.population = population;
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

    public String toJson() {
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(this);
        return json;
    }
}
