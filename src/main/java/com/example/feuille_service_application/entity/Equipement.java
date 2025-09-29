package com.example.feuille_service_application.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "equipements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // id auto-généré pour la base

    @Column(nullable = false, unique = true)
    private String code; // code unique visible (ex: G001, C002)

    @Column(nullable = false)
    private String nom;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeEquipement type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutEquipement statut;
}
