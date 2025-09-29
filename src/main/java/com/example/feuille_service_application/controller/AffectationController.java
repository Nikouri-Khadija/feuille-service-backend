package com.example.feuille_service_application.controller;

import com.example.feuille_service_application.dto.AffectationDTO;
import com.example.feuille_service_application.dto.OperateurInfoDTO;
import com.example.feuille_service_application.dto.OperateurShiftDTO;
import com.example.feuille_service_application.entity.Affectation;
import com.example.feuille_service_application.service.AffectationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/affectations")
@RequiredArgsConstructor
public class AffectationController {

    private final AffectationService affectationService;

    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PostMapping
    public Affectation assignOperateur(@RequestBody AffectationDTO dto,
                                       @RequestParam String chefUsername) {
        return affectationService.assignOperateur(dto, chefUsername);
    }

    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PutMapping("/{id}")
    public Affectation updateAffectation(@PathVariable Long id,
                                         @RequestBody AffectationDTO dto) {
        return affectationService.updateAffectation(id, dto);
    }

    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @DeleteMapping("/{id}")
    public void deleteAffectation(@PathVariable Long id) {
        affectationService.deleteAffectation(id);
    }

    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @GetMapping
    public List<Affectation> getAllAffectations() {
        return affectationService.affectationRepository.findAll();
    }

    // --- Infos de base
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @GetMapping("/operateur/{id}/info")
    public OperateurInfoDTO getOperateurInfo(@PathVariable Long id) {
        return affectationService.getOperateurInfo(id);
    }

    // --- Compteur d'heures par shift
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @GetMapping("/operateur/{id}/heures-shift")
    public OperateurShiftDTO getHeuresParShift(@PathVariable Long id) {
        return affectationService.getHeuresParShift(id);
    }
}
