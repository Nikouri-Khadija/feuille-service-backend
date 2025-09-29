package com.example.feuille_service_application.service;

import com.example.feuille_service_application.dto.OperateurDTO;
import com.example.feuille_service_application.entity.Operateur;
import com.example.feuille_service_application.entity.Poste;
import com.example.feuille_service_application.entity.Statut;
import com.example.feuille_service_application.entity.User;
import com.example.feuille_service_application.repository.OperateurRepository;
import com.example.feuille_service_application.repository.PosteRepository;
import com.example.feuille_service_application.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OperateurService {

    private final OperateurRepository operateurRepository;
    private final PosteRepository posteRepository;
    private final UserRepository userRepository;

    // ✅ Ajouter un opérateur
    public OperateurDTO ajouterOperateur(OperateurDTO dto) {
        if (operateurRepository.existsByMatricule(dto.getMatricule())) {
            throw new RuntimeException("Matricule déjà existant !");
        }

        Poste poste = posteRepository.findById(dto.getPosteId())
                .orElseThrow(() -> new RuntimeException("Poste non trouvé"));
        User chef = userRepository.findById(dto.getChefId())
                .orElseThrow(() -> new RuntimeException("Chef non trouvé"));

        Operateur operateur = Operateur.builder()
                .matricule(dto.getMatricule())
                .nomComplet(dto.getNomComplet())
                .adresse(dto.getAdresse())
                .tel(dto.getTel())
                .dateEmbauche(dto.getDateEmbauche())
                .chef(chef)
                .poste(poste)
                .statut(dto.getStatut())
                .build();

        return mapToDTO(operateurRepository.save(operateur));
    }

    // ✅ Modifier un opérateur
    public OperateurDTO modifierOperateur(Long id, OperateurDTO dto) {
        Operateur operateur = operateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Opérateur non trouvé"));

        Poste poste = posteRepository.findById(dto.getPosteId())
                .orElseThrow(() -> new RuntimeException("Poste non trouvé"));
        User chef = userRepository.findById(dto.getChefId())
                .orElseThrow(() -> new RuntimeException("Chef non trouvé"));

        operateur.setMatricule(dto.getMatricule());
        operateur.setNomComplet(dto.getNomComplet());
        operateur.setAdresse(dto.getAdresse());
        operateur.setTel(dto.getTel());
        operateur.setDateEmbauche(dto.getDateEmbauche());
        operateur.setPoste(poste);
        operateur.setChef(chef);
        operateur.setStatut(dto.getStatut());

        return mapToDTO(operateurRepository.save(operateur));
    }

    // ✅ Supprimer un opérateur
    public void supprimerOperateur(Long id) {
        if (!operateurRepository.existsById(id)) {
            throw new RuntimeException("Opérateur introuvable !");
        }
        operateurRepository.deleteById(id);
    }

    // ✅ Lister tous les opérateurs
    public List<OperateurDTO> getAllOperateurs() {
        return operateurRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Mapper Entity -> DTO
    private OperateurDTO mapToDTO(Operateur o) {
        return OperateurDTO.builder()
                .id(o.getId())
                .matricule(o.getMatricule())
                .nomComplet(o.getNomComplet())
                .adresse(o.getAdresse())
                .tel(o.getTel())
                .dateEmbauche(o.getDateEmbauche())
                .chefId(o.getChef() != null ? o.getChef().getId() : null)
                .posteId(o.getPoste() != null ? o.getPoste().getId() : null)
                .statut(o.getStatut())
                .build();
    }

    // ================= CHEF_ESCALE =================

    // ✅ Récupérer les opérateurs assignés à un chef donné
    public List<OperateurDTO> getOperateursByChef(Long chefId) {
        return operateurRepository.findByChefId(chefId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Modifier uniquement le statut d’un opérateur (par le chef)
    public OperateurDTO modifierStatutOperateur(Long operateurId, Statut statut, Long chefId) {
        Operateur operateur = operateurRepository.findById(operateurId)
                .orElseThrow(() -> new RuntimeException("Opérateur non trouvé"));

        if (operateur.getChef() == null || !operateur.getChef().getId().equals(chefId)) {
            throw new RuntimeException("Vous n’êtes pas autorisé à modifier cet opérateur !");
        }

        operateur.setStatut(statut);
        return mapToDTO(operateurRepository.save(operateur));
    }
}
