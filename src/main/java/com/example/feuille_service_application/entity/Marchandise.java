package com.example.feuille_service_application.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "marchandises")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Marchandise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @ManyToMany
    @JoinTable(
            name = "marchandise_equipements",
            joinColumns = @JoinColumn(name = "marchandise_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_code")
    )
    private List<Equipement> equipements;
}
