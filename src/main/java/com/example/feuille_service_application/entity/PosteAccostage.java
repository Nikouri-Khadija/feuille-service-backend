package com.example.feuille_service_application.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PosteAccostage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    private double longueur; // en mètres
    private double profondeur; // en mètres

    @Enumerated(EnumType.STRING)
    private StatutPoste statut;
}
