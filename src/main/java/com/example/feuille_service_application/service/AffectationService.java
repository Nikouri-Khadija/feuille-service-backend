package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.AffectationDTO;
import com.example.feuille_service_application.entity.Affectation;
import com.example.feuille_service_application.entity.Navire;
import com.example.feuille_service_application.entity.Operateur;
import com.example.feuille_service_application.entity.User;
import com.example.feuille_service_application.repository.AffectationRepository;
import com.example.feuille_service_application.repository.NavireRepository;
import com.example.feuille_service_application.repository.OperateurRepository;
import com.example.feuille_service_application.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AffectationService {

    public final AffectationRepository affectationRepository;
    private final OperateurRepository operateurRepository;
    private final NavireRepository navireRepository;
    private final UserRepository userRepository;

    // Créer une affectation
    public Affectation assignOperateur(AffectationDTO dto, String chefUsername) {
        Operateur operateur = operateurRepository.findById(dto.getOperateurId())
                .orElseThrow(() -> new RuntimeException("Opérateur non trouvé"));

        Navire navire = navireRepository.findById(dto.getNavireId())
                .orElseThrow(() -> new RuntimeException("Navire non trouvé"));

        User chef = userRepository.findByUsername(chefUsername)
                .orElseThrow(() -> new RuntimeException("Chef d'escale non trouvé"));

        Affectation affectation = Affectation.builder()
                .operateur(operateur)
                .navire(navire)
                .shift(dto.getShift())
                .operationOperateur(dto.getOperationOperateur())
                .chef(chef)
                .dateAffectation(LocalDateTime.now())
                .build();

        return affectationRepository.save(affectation);
    }

    // Modifier une affectation existante
    public Affectation updateAffectation(Long id, AffectationDTO dto) {
        Affectation affectation = affectationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Affectation non trouvée"));

        Operateur operateur = operateurRepository.findById(dto.getOperateurId())
                .orElseThrow(() -> new RuntimeException("Opérateur non trouvé"));

        Navire navire = navireRepository.findById(dto.getNavireId())
                .orElseThrow(() -> new RuntimeException("Navire non trouvé"));

        affectation.setOperateur(operateur);
        affectation.setNavire(navire);
        affectation.setShift(dto.getShift());
        affectation.setOperationOperateur(dto.getOperationOperateur());

        return affectationRepository.save(affectation);
    }

    // Supprimer une affectation
    public void deleteAffectation(Long id) {
        Affectation affectation = affectationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Affectation non trouvée"));
        affectationRepository.delete(affectation);
    }
}
