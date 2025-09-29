package com.example.feuille_service_application.dto;

import lombok.Data;

@Data
public class AffectationEquipementResponseDTO {
    private Long id;
    private String navireNom;
    private String marchandiseNom;
    private String equipementNom;
    private int quantite;
    private String commentaire;
}
