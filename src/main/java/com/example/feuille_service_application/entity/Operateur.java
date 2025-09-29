package com.example.feuille_service_application.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Operateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String matricule;

    @Column(nullable = false)
    private String nomComplet;

    private String adresse;

    private String tel;

    private LocalDate dateEmbauche;

    // Lien vers Chef d'Escale (user avec role CHEF_ESCALE)
    @ManyToOne
    @JoinColumn(name = "chef_id")
    private User chef;

    // Lien vers le poste
    @ManyToOne
    @JoinColumn(name = "poste_id")
    private Poste poste;

    // ✅ Enum au lieu d’un String
    @Enumerated(EnumType.STRING)
    private Statut statut;
}
