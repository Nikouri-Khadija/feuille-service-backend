package com.example.feuille_service_application.controller;

import com.example.feuille_service_application.dto.*;
import com.example.feuille_service_application.service.AffectationEquipementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/affectation-equipements")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AffectationEquipementController {

    private final AffectationEquipementService service;

    // Liste de toutes les affectations
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @GetMapping
    public ResponseEntity<List<AffectationEquipementResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAllAffectations());
    }

    // Ajouter une affectation
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PostMapping
    public ResponseEntity<Void> affecter(@RequestBody AffectationEquipementsRequestDTO request) {
        service.affecterEquipements(request);
        return ResponseEntity.ok().build();
    }

    // Modifier une affectation
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PutMapping("/{id}")
    public ResponseEntity<AffectationEquipementResponseDTO> modifier(@PathVariable Long id,
                                                                     @RequestBody AffectationEquipementDTO dto) {
        return ResponseEntity.ok(service.modifierAffectation(id, dto));
    }

    // Supprimer une affectation
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        service.supprimerAffectation(id);
        return ResponseEntity.ok().build();
    }
}
