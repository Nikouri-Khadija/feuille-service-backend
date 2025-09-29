package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.PosteAccostageDTO;
import com.example.feuille_service_application.entity.PosteAccostage;
import com.example.feuille_service_application.entity.StatutPoste;
import com.example.feuille_service_application.repository.PosteAccostageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PosteAccostageService {

    private final PosteAccostageRepository posteAccostageRepository;

    // Ajouter un poste
    public PosteAccostageDTO ajouterPoste(PosteAccostageDTO dto) {
        if (posteAccostageRepository.existsByNom(dto.getNom())) {
            throw new RuntimeException("Nom du poste déjà existant !");
        }

        PosteAccostage poste = PosteAccostage.builder()
                .nom(dto.getNom())
                .longueur(dto.getLongueur())
                .profondeur(dto.getProfondeur())
                .statut(dto.getStatut())
                .build();

        return mapToDTO(posteAccostageRepository.save(poste));
    }

    // Modifier un poste
    public PosteAccostageDTO modifierPoste(Long id, PosteAccostageDTO dto) {
        PosteAccostage poste = posteAccostageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poste non trouvé"));

        poste.setNom(dto.getNom());
        poste.setLongueur(dto.getLongueur());
        poste.setProfondeur(dto.getProfondeur());
        poste.setStatut(dto.getStatut());

        return mapToDTO(posteAccostageRepository.save(poste));
    }

    // Supprimer un poste
    public void supprimerPoste(Long id) {
        if (!posteAccostageRepository.existsById(id)) {
            throw new RuntimeException("Poste introuvable !");
        }
        posteAccostageRepository.deleteById(id);
    }

    // Lister tous les postes
    public List<PosteAccostageDTO> getAllPostes() {
        return posteAccostageRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Mapper Entity -> DTO
    private PosteAccostageDTO mapToDTO(PosteAccostage p) {
        return PosteAccostageDTO.builder()
                .id(p.getId())
                .nom(p.getNom())
                .longueur(p.getLongueur())
                .profondeur(p.getProfondeur())
                .statut(p.getStatut())
                .build();
    }
}
