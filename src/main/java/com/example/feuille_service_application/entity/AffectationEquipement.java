package com.example.feuille_service_application.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "affectation_equipements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffectationEquipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "navire_id", nullable = false)
    private Navire navire;

    @ManyToOne
    @JoinColumn(name = "marchandise_id", nullable = false)
    private Marchandise marchandise;

    @ManyToOne
    @JoinColumn(name = "equipement_id", nullable = false)
    private Equipement equipement;

    @Column(nullable = false)
    private int quantite;

    private String commentaire;
}
