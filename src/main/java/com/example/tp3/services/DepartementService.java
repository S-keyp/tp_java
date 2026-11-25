package com.example.tp3.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.tp3.dao.DepartementDAO;
import com.example.tp3.dto.DepartementDTO;
import com.example.tp3.entities.Departement;

import jakarta.transaction.Transactional;

@Service 
public class DepartementService {
    @Autowired
    private DepartementDAO villeDAO;

    public void initData() {
        RestTemplate rTemplate = new RestTemplate();
        String url = "https://geo.api.gouv.fr/departements";
        DepartementDTO dto = rTemplate.getForObject(url, DepartementDTO.class);
        System.out.println(dto);
    }

    public List<Departement> extractDepartements() {
        return villeDAO.getVilles();
    }   

    public Departement extractVille(int idVille){
        return villeDAO.getVilleById(idVille);
    }
    
    public List<Departement> extractVilles(String suffixe, Integer min, Integer max) {
        if (suffixe != null && min == null && max == null) {
            return villeDAO.getVilleNameLike(suffixe);
        }
        if (suffixe == null && min != null && max == null) {
            return villeDAO.getVillePopMin(min);
        }
        
        return villeDAO.getVillePopMinPopMax(min, max);
        
    }

    @Transactional
    public List<Departement> insertVille(Departement ville){
        return villeDAO.createVille(ville);
    }

    @Transactional
    public List<Departement> modifierVille(int idVille, Departement villeModifiee){
        return villeDAO.modifyVille(idVille, villeModifiee);
    }

    @Transactional
    public List<Departement> supprimerVille(int idVille) {
        return villeDAO.deleteVille(idVille);
    }
    
}
