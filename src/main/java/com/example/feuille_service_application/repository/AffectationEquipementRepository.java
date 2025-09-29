package com.example.feuille_service_application.repository;

import com.example.feuille_service_application.entity.AffectationEquipement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AffectationEquipementRepository extends JpaRepository<AffectationEquipement, Long> {
    List<AffectationEquipement> findAllByNavireId(Long navireId);
}
