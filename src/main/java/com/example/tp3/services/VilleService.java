package com.example.tp3.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tp3.dao.VilleDAO;
import com.example.tp3.dto.VilleDTO;
import com.example.tp3.entities.Ville;
import com.example.tp3.exceptions.VilleInsertionException;
import com.example.tp3.object_mapper.DTOMapper;

import jakarta.transaction.Transactional;

@Service
public class VilleService {
    @Autowired
    private VilleDAO villeDAO;
    private DTOMapper dtoMapper;

    public List<VilleDTO> extractVilles() {
        List<Ville> villes = villeDAO.getVilles();
        List<VilleDTO> villesDto = new ArrayList<>();
        for (Ville v : villes) {
            villesDto.add(dtoMapper.versVilleDTO(v));
        }
        return villesDto;
    }

    public VilleDTO extractVille(int idVille) {
        return dtoMapper.versVilleDTO(villeDAO.getVilleById(idVille));
    }

    public List<VilleDTO> extractVilles(String suffixe, Integer min, Integer max) {
        List<VilleDTO> villesDto = new ArrayList<>();
        if (suffixe != null && min == null && max == null) {
            for (Ville v : villeDAO.getVilleNameLike(suffixe)) {
                villesDto.add(dtoMapper.versVilleDTO(v));
            }
        } else if (suffixe == null && min != null && max == null) {
            for (Ville v : villeDAO.getVillePopMin(min)) {
                villesDto.add(dtoMapper.versVilleDTO(v));
            }
        } else {
            for (Ville v : villeDAO.getVillePopMinPopMax(min, max)) {
                villesDto.add(dtoMapper.versVilleDTO(v));
            }
        }

        return villesDto;
    }

    @Transactional
    public List<Ville> insertVille(Ville ville) throws VilleInsertionException {
        if (ville.getNom().isBlank() || ville.getPopulation() < 1) {
            throw new VilleInsertionException();
        }
        return villeDAO.createVille(ville);
    }

    @Transactional
    public List<Ville> modifierVille(int idVille, Ville villeModifiee) {
        return villeDAO.modifyVille(idVille, villeModifiee);
    }

    @Transactional
    public List<Ville> supprimerVille(int idVille) {
        return villeDAO.deleteVille(idVille);
    }
}
