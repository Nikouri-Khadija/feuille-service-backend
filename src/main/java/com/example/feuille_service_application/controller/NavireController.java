package com.example.feuille_service_application.controller;

import com.example.feuille_service_application.dto.NavireRequestDTO;
import com.example.feuille_service_application.dto.NavireResponseDTO;
import com.example.feuille_service_application.service.NavireService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/navires")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // optionnel pour autoriser les appels depuis le frontend
public class NavireController {

    private final NavireService navireService;

    // ✅ Ajouter un navire
    @PostMapping
    public ResponseEntity<NavireResponseDTO> ajouterNavire(@RequestBody NavireRequestDTO dto) {
        NavireResponseDTO created = navireService.ajouterNavire(dto);
        return ResponseEntity.ok(created);
    }

    // ✅ Modifier un navire
    @PutMapping("/{id}")
    public ResponseEntity<NavireResponseDTO> modifierNavire(
            @PathVariable Long id,
            @RequestBody NavireRequestDTO dto) {
        NavireResponseDTO updated = navireService.modifierNavire(id, dto);
        return ResponseEntity.ok(updated);
    }

    // ✅ Supprimer un navire
    @DeleteMapping("/{id}")
    public ResponseEntity<String> supprimerNavire(@PathVariable Long id) {
        navireService.supprimerNavire(id);
        return ResponseEntity.ok("Navire supprimé avec succès ✅");
    }

    // ✅ Lister tous les navires
    @GetMapping
    public ResponseEntity<List<NavireResponseDTO>> getAllNavires() {
        List<NavireResponseDTO> navires = navireService.getAllNavires();
        return ResponseEntity.ok(navires);
    }
}
