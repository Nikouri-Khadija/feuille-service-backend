package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.EquipementDTO;
import com.example.feuille_service_application.entity.Equipement;
import com.example.feuille_service_application.entity.StatutEquipement;
import com.example.feuille_service_application.entity.TypeEquipement;
import com.example.feuille_service_application.repository.EquipementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EquipementService {

    private final EquipementRepository equipementRepository;

    // Ajouter un équipement
    public EquipementDTO ajouterEquipement(EquipementDTO dto) {
        if (equipementRepository.existsByNom(dto.getNom()) || equipementRepository.existsByCode(dto.getCode())) {
            throw new RuntimeException("Nom ou code déjà utilisé !");
        }

        Equipement eq = Equipement.builder()
                .code(dto.getCode())
                .nom(dto.getNom())
                .type(dto.getType())
                .statut(dto.getStatut())
                .build();

        return mapToDTO(equipementRepository.save(eq));
    }

    // Modifier un équipement
    public EquipementDTO modifierEquipement(Long id, EquipementDTO dto) {
        Equipement eq = equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipement non trouvé"));

        eq.setCode(dto.getCode());
        eq.setNom(dto.getNom());
        eq.setType(dto.getType());
        eq.setStatut(dto.getStatut());

        return mapToDTO(equipementRepository.save(eq));
    }

    // Supprimer un équipement
    public void supprimerEquipement(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new RuntimeException("Equipement introuvable !");
        }
        equipementRepository.deleteById(id);
    }

    // Lister tous les équipements
    public List<EquipementDTO> getAllEquipements() {
        return equipementRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Mapper Entity -> DTO
    private EquipementDTO mapToDTO(Equipement eq) {
        return EquipementDTO.builder()
                .id(eq.getId())
                .code(eq.getCode())
                .nom(eq.getNom())
                .type(eq.getType())
                .statut(eq.getStatut())
                .build();
    }

    // Liste déroulante des types
    public TypeEquipement[] getTypesEquipements() {
        return TypeEquipement.values();
    }

    // Liste déroulante des statuts
    public StatutEquipement[] getStatutsEquipements() {
        return StatutEquipement.values();
    }
}
