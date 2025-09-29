package com.example.feuille_service_application.repository;

import com.example.feuille_service_application.entity.Navire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NavireRepository extends JpaRepository<Navire, Long> {
}
