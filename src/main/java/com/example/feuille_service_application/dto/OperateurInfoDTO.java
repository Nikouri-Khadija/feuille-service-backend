package com.example.feuille_service_application.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OperateurInfoDTO {
    private String matricule;
    private String nomComplet;
    private int joursTravailles;
    private int totalHeures;
}
