package com.example.tp3.object_mapper;

import org.springframework.stereotype.Component;

import com.example.tp3.dto.DepartementDTO;
import com.example.tp3.dto.VilleDTO;
import com.example.tp3.entities.Departement;
import com.example.tp3.entities.Ville;

@Component
public class DTOMapper {
    public VilleDTO versVilleDTO(Ville ville) {
        Departement departement = ville.getDepartement();
        VilleDTO dto = new VilleDTO();
        dto.setId(ville.getId());
        dto.setNom(ville.getNom());
        dto.setPopulation(ville.getPopulation());
        dto.setDateMaj(ville.getDateMaj());
        dto.setIdDepartement(departement.getId());
        dto.setCodeDepartement(String.valueOf(departement.getCode()));
        return dto;
    }

    public DepartementDTO versDepartementDTO(Departement departement) {
        DepartementDTO dto = new DepartementDTO();
        dto.setId(departement.getId());
        dto.setCode(String.valueOf(departement.getCode()));
        dto.setDateMaj(departement.getDateMaj());
        dto.setNom(departement.getNom());
        return dto;
    }
}