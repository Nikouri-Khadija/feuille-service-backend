package com.example.feuille_service_application.controller;

import com.example.feuille_service_application.dto.OperateurDTO;
import com.example.feuille_service_application.entity.Statut;
import com.example.feuille_service_application.service.OperateurService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operateurs")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@SecurityRequirement(name = "bearerAuth")
public class OperateurController {

    private final OperateurService operateurService;

    // ================= RH =================
    @PreAuthorize("hasRole('RH')")
    @PostMapping
    public ResponseEntity<OperateurDTO> ajouterOperateur(@RequestBody OperateurDTO dto) {
        return ResponseEntity.ok(operateurService.ajouterOperateur(dto));
    }

    @PreAuthorize("hasRole('RH')")
    @PutMapping("/{id}")
    public ResponseEntity<OperateurDTO> modifierOperateur(@PathVariable Long id, @RequestBody OperateurDTO dto) {
        return ResponseEntity.ok(operateurService.modifierOperateur(id, dto));
    }

    @PreAuthorize("hasRole('RH')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerOperateur(@PathVariable Long id) {
        operateurService.supprimerOperateur(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('RH')")
    @GetMapping
    public ResponseEntity<List<OperateurDTO>> getAllOperateurs() {
        return ResponseEntity.ok(operateurService.getAllOperateurs());
    }

    // ================= CHEF_ESCALE =================

    // ✅ Lister ses opérateurs
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @GetMapping("/chef/{chefId}")
    public ResponseEntity<List<OperateurDTO>> getOperateursByChef(@PathVariable Long chefId) {
        return ResponseEntity.ok(operateurService.getOperateursByChef(chefId));
    }

    // ✅ Modifier uniquement le statut de ses opérateurs
    @PreAuthorize("hasRole('CHEF_ESCALE')")
    @PatchMapping("/{operateurId}/statut")
    public ResponseEntity<OperateurDTO> modifierStatutOperateur(
            @PathVariable Long operateurId,
            @RequestParam Statut statut,
            @RequestParam Long chefId) {

        return ResponseEntity.ok(
                operateurService.modifierStatutOperateur(operateurId, statut, chefId)
        );
    }
}
