package com.example.feuille_service_application.controller;

import com.example.feuille_service_application.dto.PosteAccostageDTO;
import com.example.feuille_service_application.service.PosteAccostageService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/postes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@SecurityRequirement(name = "bearerAuth")
public class PosteAccostageController {

    private final PosteAccostageService posteService;

    // Lister tous les postes (CHEF_ESCALE)
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @GetMapping
    public ResponseEntity<List<PosteAccostageDTO>> getAllPostes() {
        return ResponseEntity.ok(posteService.getAllPostes());
    }

    // Ajouter un poste (CHEF_ESCALE)
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PostMapping
    public ResponseEntity<PosteAccostageDTO> ajouterPoste(@RequestBody PosteAccostageDTO dto) {
        return ResponseEntity.ok(posteService.ajouterPoste(dto));
    }

    // Modifier un poste (CHEF_ESCALE)
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PutMapping("/{id}")
    public ResponseEntity<PosteAccostageDTO> modifierPoste(@PathVariable Long id, @RequestBody PosteAccostageDTO dto) {
        return ResponseEntity.ok(posteService.modifierPoste(id, dto));
    }

    // Supprimer un poste (CHEF_ESCALE)
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> supprimerPoste(@PathVariable Long id) {
        posteService.supprimerPoste(id);
        return ResponseEntity.ok("Poste supprimé avec succès");
    }}

