package com.example.feuille_service_application.dto;


import com.example.feuille_service_application.entity.Operation;
import com.example.feuille_service_application.entity.Stevedore;

import lombok.Data;

@Data
public class NavireRequestDTO {
    private String nom;
    private String consignataire;
    private Stevedore stevedore;
    private Long posteId;
    private Long marchandiseId;
    private Operation operation;
}
