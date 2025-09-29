package com.example.feuille_service_application.controller;

import com.example.feuille_service_application.dto.EquipementDTO;
import com.example.feuille_service_application.entity.StatutEquipement;
import com.example.feuille_service_application.entity.TypeEquipement;
import com.example.feuille_service_application.service.EquipementService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@SecurityRequirement(name = "bearerAuth")
public class EquipementController {

    private final EquipementService equipementService;

    @PreAuthorize("hasRole('DIV_TECH')")
    @PostMapping
    public ResponseEntity<EquipementDTO> ajouterEquipement(@RequestBody EquipementDTO dto) {
        return ResponseEntity.ok(equipementService.ajouterEquipement(dto));
    }

    @PreAuthorize("hasRole('DIV_TECH')")
    @PutMapping("/{id}")
    public ResponseEntity<EquipementDTO> modifierEquipement(@PathVariable Long id,
                                                            @RequestBody EquipementDTO dto) {
        return ResponseEntity.ok(equipementService.modifierEquipement(id, dto));
    }

    @PreAuthorize("hasRole('DIV_TECH')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> supprimerEquipement(@PathVariable Long id) {
        equipementService.supprimerEquipement(id);
        return ResponseEntity.ok("Equipement supprimé avec succès !");
    }


    @PreAuthorize("hasRole('DIV_TECH')")
    @GetMapping
    public ResponseEntity<List<EquipementDTO>> getAllEquipements() {
        return ResponseEntity.ok(equipementService.getAllEquipements());
    }

    @PreAuthorize("hasRole('DIV_TECH')")
    @GetMapping("/types")
    public ResponseEntity<TypeEquipement[]> getTypesEquipements() {
        return ResponseEntity.ok(equipementService.getTypesEquipements());
    }

    @PreAuthorize("hasRole('DIV_TECH')")
    @GetMapping("/statuts")
    public ResponseEntity<StatutEquipement[]> getStatutsEquipements() {
        return ResponseEntity.ok(equipementService.getStatutsEquipements());
    }
}
