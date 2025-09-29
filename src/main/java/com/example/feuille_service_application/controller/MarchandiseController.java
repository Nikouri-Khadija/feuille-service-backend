package com.example.feuille_service_application.controller;

import com.example.feuille_service_application.dto.MarchandiseDTO;
import com.example.feuille_service_application.service.MarchandiseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marchandises")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MarchandiseController {

    private final MarchandiseService marchandiseService;

    // Ajouter une marchandise
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PostMapping
    public ResponseEntity<MarchandiseDTO> ajouterMarchandise(@RequestBody MarchandiseDTO dto) {
        return ResponseEntity.ok(marchandiseService.ajouterMarchandise(dto));
    }

    // Modifier une marchandise
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PutMapping("/{id}")
    public ResponseEntity<MarchandiseDTO> modifierMarchandise(@PathVariable Long id,
                                                              @RequestBody MarchandiseDTO dto) {
        return ResponseEntity.ok(marchandiseService.modifierMarchandise(id, dto));
    }

    // Supprimer une marchandise
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerMarchandise(@PathVariable Long id) {
        marchandiseService.supprimerMarchandise(id);
        return ResponseEntity.ok().build(); // Retour 200 OK au lieu de 204
    }

    // Lister toutes les marchandises
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @GetMapping
    public ResponseEntity<List<MarchandiseDTO>> getAllMarchandises() {
        return ResponseEntity.ok(marchandiseService.getAllMarchandises());
    }
}
