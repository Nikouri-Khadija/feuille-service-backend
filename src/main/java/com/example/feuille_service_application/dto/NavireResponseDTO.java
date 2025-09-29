package com.example.feuille_service_application.dto;


import com.example.feuille_service_application.entity.Operation;
import com.example.feuille_service_application.entity.Stevedore;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NavireResponseDTO {
    private Long id;
    private String nom;
    private String consignataire;
    private Stevedore stevedore;
    private String posteNom;
    private String marchandiseNom;
    private Operation operation;
    private LocalDateTime dateAffectation;
}
