package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.AffectationDTO;
import com.example.feuille_service_application.dto.OperateurInfoDTO;
import com.example.feuille_service_application.dto.OperateurShiftDTO;
import com.example.feuille_service_application.entity.*;
import com.example.feuille_service_application.repository.AffectationRepository;
import com.example.feuille_service_application.repository.NavireRepository;
import com.example.feuille_service_application.repository.OperateurRepository;
import com.example.feuille_service_application.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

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
    // --- Endpoint 1 : infos de base d'un opérateur
    public OperateurInfoDTO getOperateurInfo(Long operateurId) {
        Operateur operateur = operateurRepository.findById(operateurId)
                .orElseThrow(() -> new RuntimeException("Opérateur non trouvé"));

        List<Affectation> affectations = affectationRepository.findAllByOperateurId(operateurId);

        int joursTravailles = (int) affectations.stream()
                .map(a -> a.getDateAffectation().toLocalDate())
                .distinct()
                .count();

        int totalHeures = affectations.size() * 8; // Chaque shift = 8h

        return OperateurInfoDTO.builder()
                .matricule(operateur.getMatricule())
                .nomComplet(operateur.getNomComplet())
                .joursTravailles(joursTravailles)
                .totalHeures(totalHeures)
                .build();
    }

    // --- Endpoint 2 : compteur d'heures par shift
    public OperateurShiftDTO getHeuresParShift(Long operateurId) {
        Operateur operateur = operateurRepository.findById(operateurId)
                .orElseThrow(() -> new RuntimeException("Opérateur non trouvé"));

        List<Affectation> affectations = affectationRepository.findAllByOperateurId(operateurId);

        Map<Shift, Integer> heuresParShift = new EnumMap<>(Shift.class);
        for (Shift s : Shift.values()) {
            heuresParShift.put(s, 0);
        }

        for (Affectation a : affectations) {
            heuresParShift.put(a.getShift(), heuresParShift.get(a.getShift()) + 8); // Chaque shift = 8h
        }

        return OperateurShiftDTO.builder()
                .matricule(operateur.getMatricule())
                .nomComplet(operateur.getNomComplet())
                .heuresParShift(heuresParShift)
                .build();
    }
}
