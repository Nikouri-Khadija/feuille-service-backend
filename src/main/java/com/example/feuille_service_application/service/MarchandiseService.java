package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.MarchandiseDTO;
import com.example.feuille_service_application.entity.Equipement;
import com.example.feuille_service_application.entity.Marchandise;
import com.example.feuille_service_application.repository.EquipementRepository;
import com.example.feuille_service_application.repository.MarchandiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MarchandiseService {

    private final MarchandiseRepository marchandiseRepository;
    private final EquipementRepository equipementRepository;

    // Ajouter une marchandise
    public MarchandiseDTO ajouterMarchandise(MarchandiseDTO dto) {
        List<Equipement> equipements = equipementRepository.findAllByCodeIn(dto.getEquipementsCodes());

        if (equipements.size() != dto.getEquipementsCodes().size()) {
            throw new RuntimeException("Certains équipements n'existent pas !");
        }

        Marchandise m = Marchandise.builder()
                .nom(dto.getNom())
                .equipements(equipements)
                .build();

        return mapToDTO(marchandiseRepository.save(m));
    }

    // Modifier une marchandise
    public MarchandiseDTO modifierMarchandise(Long id, MarchandiseDTO dto) {
        Marchandise m = marchandiseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marchandise non trouvée !"));

        List<Equipement> equipements = equipementRepository.findAllByCodeIn(dto.getEquipementsCodes());

        if (equipements.size() != dto.getEquipementsCodes().size()) {
            throw new RuntimeException("Certains équipements n'existent pas !");
        }

        m.setNom(dto.getNom());
        m.setEquipements(equipements);

        return mapToDTO(marchandiseRepository.save(m));
    }

    // Supprimer une marchandise
    public void supprimerMarchandise(Long id) {
        if (!marchandiseRepository.existsById(id)) {
            throw new RuntimeException("Marchandise introuvable !");
        }
        marchandiseRepository.deleteById(id);
    }

    // Lister toutes les marchandises
    public List<MarchandiseDTO> getAllMarchandises() {
        return marchandiseRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Mapper Entity -> DTO
    private MarchandiseDTO mapToDTO(Marchandise m) {
        List<String> codes = m.getEquipements().stream()
                .map(Equipement::getCode)
                .collect(Collectors.toList());

        return MarchandiseDTO.builder()
                .id(m.getId())
                .nom(m.getNom())
                .equipementsCodes(codes)
                .build();
    }
}
