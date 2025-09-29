package com.example.feuille_service_application.dto;

import com.example.feuille_service_application.entity.StatutEquipement;
import com.example.feuille_service_application.entity.TypeEquipement;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipementDTO {
    private Long id;
    private String code;
    private String nom;
    private TypeEquipement type;
    private StatutEquipement statut;
}
