package com.example.feuille_service_application.dto;

import com.example.feuille_service_application.entity.Statut;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OperateurDTO {

    private Long id;
    private String matricule;
    private String nomComplet;
    private String adresse;
    private String tel;
    private LocalDate dateEmbauche;
    private Long chefId; // id du User avec role CHEF_ESCALE
    private Long posteId;
    private Statut statut;
}
