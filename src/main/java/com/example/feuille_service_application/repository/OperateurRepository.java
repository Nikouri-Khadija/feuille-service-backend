package com.example.feuille_service_application.repository;

import com.example.feuille_service_application.entity.Operateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface OperateurRepository extends JpaRepository<Operateur, Long> {
    boolean existsByMatricule(String matricule);
    // ✅ Tous les opérateurs assignés à un chef
    List<Operateur> findByChefId(Long chefId);

}
