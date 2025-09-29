package com.example.feuille_service_application.repository;

import com.example.feuille_service_application.entity.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipementRepository extends JpaRepository<Equipement, Long> {
    boolean existsByNom(String nom);
    boolean existsByCode(String code);
    List<Equipement> findAllByCodeIn(List<String> codes);// vérification unicité du code
}
