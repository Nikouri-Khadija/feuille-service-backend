package com.example.feuille_service_application.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "navires")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Navire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String consignataire;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Stevedore stevedore;

    @ManyToOne
    @JoinColumn(name = "poste_id", nullable = false)
    private PosteAccostage poste;

    @ManyToOne
    @JoinColumn(name = "marchandise_id", nullable = false)
    private Marchandise marchandise;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Operation operation;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dateAffectation;
}
