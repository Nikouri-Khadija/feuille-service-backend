package com.example.feuille_service_application.repository;

import com.example.feuille_service_application.entity.Affectation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AffectationRepository extends JpaRepository<Affectation, Long> {
    List<Affectation> findAllByOperateurId(Long operateurId);
}
