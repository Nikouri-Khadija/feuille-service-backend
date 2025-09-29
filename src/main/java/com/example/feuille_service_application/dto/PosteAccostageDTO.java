package com.example.feuille_service_application.dto;

import com.example.feuille_service_application.entity.StatutPoste;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PosteAccostageDTO {

    private Long id;
    private String nom;
    private double longueur;
    private double profondeur;
    private StatutPoste statut;
}
