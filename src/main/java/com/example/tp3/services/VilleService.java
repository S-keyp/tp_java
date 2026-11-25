package com.example.tp3.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tp3.dao.VilleDAO;
import com.example.tp3.entities.Ville;
import com.example.tp3.exceptions.VilleInsertionException;

import jakarta.transaction.Transactional;

@Service 
public class VilleService {
    @Autowired
    private VilleDAO villeDAO;

    public List<Ville> extractVilles() {
        return villeDAO.getVilles();
    }   

    public Ville extractVille(int idVille){
        return villeDAO.getVilleById(idVille);
    }
    
    public List<Ville> extractVilles(String suffixe, Integer min, Integer max) {
        if (suffixe != null && min == null && max == null) {
            return villeDAO.getVilleNameLike(suffixe);
        }
        if (suffixe == null && min != null && max == null) {
            return villeDAO.getVillePopMin(min);
        }
        
        return villeDAO.getVillePopMinPopMax(min, max);
        
    }

    @Transactional
    public List<Ville> insertVille(Ville ville) throws VilleInsertionException {
        if (ville.getNom().isBlank() || ville.getPopulation() < 1) {
            throw new VilleInsertionException();
        }
        return villeDAO.createVille(ville);
    }

    @Transactional
    public List<Ville> modifierVille(int idVille, Ville villeModifiee){
        return villeDAO.modifyVille(idVille, villeModifiee);
    }

    @Transactional
    public List<Ville> supprimerVille(int idVille) {
        return villeDAO.deleteVille(idVille);
    }
}
