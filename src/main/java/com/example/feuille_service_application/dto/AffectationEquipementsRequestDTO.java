package com.example.feuille_service_application.dto;

import lombok.Data;

import java.util.List;

@Data
public class AffectationEquipementsRequestDTO {
    private Long navireId;
    private Long marchandiseId;
    private List<AffectationEquipementDTO> equipements;
}
