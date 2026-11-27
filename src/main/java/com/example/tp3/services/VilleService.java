package com.example.tp3.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
    private static final Logger LOGGER = LoggerFactory.getLogger(VilleService.class);

    private Ville sign(Ville ville) {
        Authentication utilisateur = SecurityContextHolder.getContext().getAuthentication();
        ville.setUserMaj(utilisateur.getName());
        ville.setDateMaj(LocalDateTime.now());
        return ville;
    }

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
        LOGGER.info("Modification ville : id={}, nom={}", ville.getId(),
                ville.getNom());
        return villeDAO.createVille(sign(ville));
    }

    @Transactional
    public List<Ville> modifierVille(int idVille, Ville villeModifiee) {
        LOGGER.info("Modification ville : id={}, nom={}", villeModifiee.getId(),
                villeModifiee.getNom());
        return villeDAO.modifyVille(idVille, sign(villeModifiee));
    }

    @Transactional
    public List<Ville> supprimerVille(int idVille) {
        String utilisateur = SecurityContextHolder.getContext().getAuthentication().getName();
        LOGGER.info("Suppression ville : utilisateur={}, id={}", utilisateur, idVille);
        return villeDAO.deleteVille(idVille);
    }
}
