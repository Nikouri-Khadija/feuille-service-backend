package com.example.feuille_service_application.dto;

import lombok.Data;

@Data
public class AffectationEquipementDTO {
    private Long equipementId;
    private int quantite;
    private String commentaire;
}