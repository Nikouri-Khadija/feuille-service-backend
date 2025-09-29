package com.example.feuille_service_application.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "affectations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Affectation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Opérateur affecté
    @ManyToOne
    @JoinColumn(name = "operateur_id", nullable = false)
    private Operateur operateur;

    // Date d’affectation générée automatiquement
    @Column(nullable = false, updatable = false)
    private LocalDateTime dateAffectation;

    // Shift
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Shift shift;

    // Type d'opération spécifique à l'opérateur
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperationOperateur operationOperateur;

    // Navire associé
    @ManyToOne
    @JoinColumn(name = "navire_id", nullable = false)
    private Navire navire;

    // Chef d’escale qui fait l’affectation
    @ManyToOne
    @JoinColumn(name = "chef_id", nullable = false)
    private User chef;
}
