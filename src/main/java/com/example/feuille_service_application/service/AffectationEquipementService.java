package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.*;
import com.example.feuille_service_application.entity.*;
import com.example.feuille_service_application.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AffectationEquipementService {

    private final AffectationEquipementRepository affectationRepo;
    private final EquipementRepository equipementRepo;
    private final NavireRepository navireRepo;
    private final MarchandiseRepository marchandiseRepo;

    // Récupérer tous les équipements affectés à un navire
    public List<AffectationEquipementResponseDTO> getAllAffectations() {
        return affectationRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Ajouter une affectation
    public void affecterEquipements(AffectationEquipementsRequestDTO request) {
        Navire navire = navireRepo.findById(request.getNavireId())
                .orElseThrow(() -> new RuntimeException("Navire introuvable !"));
        Marchandise marchandise = marchandiseRepo.findById(request.getMarchandiseId())
                .orElseThrow(() -> new RuntimeException("Marchandise introuvable !"));

        for (AffectationEquipementDTO dto : request.getEquipements()) {
            Equipement e = equipementRepo.findById(dto.getEquipementId())
                    .orElseThrow(() -> new RuntimeException("Equipement introuvable !"));

            if (e.getStatut() != StatutEquipement.DISPONIBLE) {
                throw new RuntimeException("Equipement " + e.getNom() + " non disponible !");
            }

            // Marquer l’équipement comme utilisé
            e.setStatut(StatutEquipement.EN_SERVICE);
            equipementRepo.save(e);

            AffectationEquipement affectation = AffectationEquipement.builder()
                    .navire(navire)
                    .marchandise(marchandise)
                    .equipement(e)
                    .quantite(dto.getQuantite())
                    .commentaire(dto.getCommentaire())
                    .build();

            affectationRepo.save(affectation);
        }
    }

    // Modifier une affectation
    public AffectationEquipementResponseDTO modifierAffectation(Long id, AffectationEquipementDTO dto) {
        AffectationEquipement affectation = affectationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Affectation introuvable !"));

        Equipement e = equipementRepo.findById(dto.getEquipementId())
                .orElseThrow(() -> new RuntimeException("Equipement introuvable !"));

        affectation.setEquipement(e);
        affectation.setQuantite(dto.getQuantite());
        affectation.setCommentaire(dto.getCommentaire());

        return mapToResponse(affectationRepo.save(affectation));
    }

    // Supprimer une affectation
    public void supprimerAffectation(Long id) {
        if (!affectationRepo.existsById(id)) {
            throw new RuntimeException("Affectation introuvable !");
        }
        affectationRepo.deleteById(id);
    }

    // Mapper Entity -> DTO
    private AffectationEquipementResponseDTO mapToResponse(AffectationEquipement affectation) {
        AffectationEquipementResponseDTO dto = new AffectationEquipementResponseDTO();
        dto.setId(affectation.getId());
        dto.setNavireNom(affectation.getNavire().getNom());
        dto.setMarchandiseNom(affectation.getMarchandise().getNom());
        dto.setEquipementNom(affectation.getEquipement().getNom());
        dto.setQuantite(affectation.getQuantite());
        dto.setCommentaire(affectation.getCommentaire());
        return dto;
    }
}
