package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.NavireRequestDTO;
import com.example.feuille_service_application.dto.NavireResponseDTO;
import com.example.feuille_service_application.entity.*;
import com.example.feuille_service_application.repository.MarchandiseRepository;
import com.example.feuille_service_application.repository.NavireRepository;
import com.example.feuille_service_application.repository.PosteAccostageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NavireService {

    private final NavireRepository navireRepository;
    private final PosteAccostageRepository posteAccostageRepository;
    private final MarchandiseRepository marchandiseRepository;

    // ✅ Ajouter un navire
    public NavireResponseDTO ajouterNavire(NavireRequestDTO dto) {
        PosteAccostage poste = posteAccostageRepository.findById(dto.getPosteId())
                .orElseThrow(() -> new RuntimeException("Poste d'accostage introuvable !"));

        // ✅ Vérifier que le poste est DISPONIBLE
        if (poste.getStatut() != StatutPoste.DISPONIBLE) {
            throw new RuntimeException("Le poste " + poste.getNom() + " est actuellement " + poste.getStatut() + " !");
        }

        Marchandise marchandise = marchandiseRepository.findById(dto.getMarchandiseId())
                .orElseThrow(() -> new RuntimeException("Marchandise introuvable !"));

        Navire navire = Navire.builder()
                .nom(dto.getNom())
                .consignataire(dto.getConsignataire())
                .stevedore(dto.getStevedore())
                .poste(poste)
                .marchandise(marchandise)
                .operation(dto.getOperation())
                .dateAffectation(LocalDateTime.now()) // ✅ Générée automatiquement
                .build();

        // ✅ Mettre à jour le statut du poste
        poste.setStatut(StatutPoste.OCCUPE);
        posteAccostageRepository.save(poste);

        return mapToResponse(navireRepository.save(navire));
    }

    // ✅ Modifier un navire
    public NavireResponseDTO modifierNavire(Long id, NavireRequestDTO dto) {
        Navire navire = navireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Navire introuvable !"));

        PosteAccostage poste = posteAccostageRepository.findById(dto.getPosteId())
                .orElseThrow(() -> new RuntimeException("Poste d'accostage introuvable !"));

        // ✅ Vérifier le statut du poste
        if (!poste.getId().equals(navire.getPoste().getId()) && poste.getStatut() != StatutPoste.DISPONIBLE) {
            throw new RuntimeException("Le poste " + poste.getNom() + " n'est pas disponible pour l'affectation !");
        }

        Marchandise marchandise = marchandiseRepository.findById(dto.getMarchandiseId())
                .orElseThrow(() -> new RuntimeException("Marchandise introuvable !"));

        // ✅ Si on change de poste, libérer l'ancien
        if (!poste.getId().equals(navire.getPoste().getId())) {
            PosteAccostage ancienPoste = navire.getPoste();
            ancienPoste.setStatut(StatutPoste.DISPONIBLE);
            posteAccostageRepository.save(ancienPoste);

            poste.setStatut(StatutPoste.OCCUPE);
            posteAccostageRepository.save(poste);
        }

        navire.setNom(dto.getNom());
        navire.setConsignataire(dto.getConsignataire());
        navire.setStevedore(dto.getStevedore());
        navire.setPoste(poste);
        navire.setMarchandise(marchandise);
        navire.setOperation(dto.getOperation());

        return mapToResponse(navireRepository.save(navire));
    }

    // ✅ Supprimer un navire
    public void supprimerNavire(Long id) {
        Navire navire = navireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Navire introuvable !"));

        // ✅ Libérer le poste associé
        PosteAccostage poste = navire.getPoste();
        if (poste != null) {
            poste.setStatut(StatutPoste.DISPONIBLE);
            posteAccostageRepository.save(poste);
        }

        navireRepository.delete(navire);
    }

    // ✅ Lister tous les navires
    public List<NavireResponseDTO> getAllNavires() {
        return navireRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ Mapper Entity -> ResponseDTO
    private NavireResponseDTO mapToResponse(Navire navire) {
        NavireResponseDTO response = new NavireResponseDTO();
        response.setId(navire.getId());
        response.setNom(navire.getNom());
        response.setConsignataire(navire.getConsignataire());
        response.setStevedore(navire.getStevedore());
        response.setPosteNom(navire.getPoste() != null ? navire.getPoste().getNom() : null);
        response.setMarchandiseNom(navire.getMarchandise() != null ? navire.getMarchandise().getNom() : null);
        response.setOperation(navire.getOperation());
        response.setDateAffectation(navire.getDateAffectation());
        return response;
    }
}
