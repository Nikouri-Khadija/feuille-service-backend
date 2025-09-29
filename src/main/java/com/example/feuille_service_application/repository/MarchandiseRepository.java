package com.example.feuille_service_application.repository;

import com.example.feuille_service_application.entity.Marchandise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarchandiseRepository extends JpaRepository<Marchandise, Long> {
    boolean existsByNom(String nom);
}
