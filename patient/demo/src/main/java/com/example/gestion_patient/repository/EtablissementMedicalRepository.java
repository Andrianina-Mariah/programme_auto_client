package com.example.gestion_patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion_patient.entity.EtablissementMedical;

public interface EtablissementMedicalRepository extends JpaRepository<EtablissementMedical, Integer> {
    
}
