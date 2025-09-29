package com.example.feuille_service_application.repository;

import com.example.feuille_service_application.entity.PosteAccostage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PosteAccostageRepository extends JpaRepository<PosteAccostage, Long> {
    boolean existsByNom(String nom);
}
