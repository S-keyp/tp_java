package com.example.tp3.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.tp3.dao.DepartementDAO;
import com.example.tp3.dto.DepartementDTO;
import com.example.tp3.entities.Departement;
import com.example.tp3.object_mapper.DTOMapper;

import jakarta.transaction.Transactional;

@Service
public class DepartementService {
    @Autowired
    private DepartementDAO departementDAO;
    private DTOMapper dtoMapper;

    private Departement sign(Departement departement) {
        Authentication utilisateur = SecurityContextHolder.getContext().getAuthentication();
        departement.setUserMaj(utilisateur == null ? "initialisation" : utilisateur.getName());
        departement.setDateMaj(LocalDateTime.now());
        return departement;
    }

    public List<DepartementDTO> extractDepartements() {
        List<DepartementDTO> departementDtos = new ArrayList<>();
        for (Departement d : departementDAO.getDepartements()) {
            departementDtos.add(dtoMapper.versDepartementDTO(d));
        }
        return departementDtos;
    }

    public DepartementDTO extractDepartement(int idDepartement) {
        return dtoMapper.versDepartementDTO(departementDAO.getDepartementById(idDepartement));
    }

    public List<DepartementDTO> extractDepartements(String suffixe, Integer min, Integer max) {
        List<DepartementDTO> departementDtos = new ArrayList<>();
        if (suffixe != null && min == null && max == null) {
            for (Departement v : departementDAO.getDepartementNameLike(suffixe)) {
                departementDtos.add(dtoMapper.versDepartementDTO(v));
            }
        } else if (suffixe == null && min != null && max == null) {
            for (Departement v : departementDAO.getDepartementPopMin(min)) {
                departementDtos.add(dtoMapper.versDepartementDTO(v));
            }
        } else {
            for (Departement v : departementDAO.getDepartementPopMinPopMax(min, max)) {
                departementDtos.add(dtoMapper.versDepartementDTO(v));
            }
        }

        return departementDtos;
    }

    @Transactional
    public List<Departement> insertDepartement(Departement departement) {
        return departementDAO.createDepartement(sign(departement));
    }

    @Transactional
    public List<Departement> modifierDepartement(int idDepartement, Departement departementModifiee) {
        return departementDAO.modifyDepartement(idDepartement, sign(departementModifiee));
    }

    @Transactional
    public List<Departement> supprimerDepartement(int idDepartement) {
        return departementDAO.deleteDepartement(idDepartement);
    }

}
