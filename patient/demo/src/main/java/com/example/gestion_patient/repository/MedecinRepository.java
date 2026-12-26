package com.example.gestion_patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion_patient.entity.Medecin;

public interface MedecinRepository extends JpaRepository<Medecin, Integer> {
    
}
