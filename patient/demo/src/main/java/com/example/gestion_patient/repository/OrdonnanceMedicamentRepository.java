package com.example.gestion_patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gestion_patient.entity.OrdonnanceMedicament;
import com.example.gestion_patient.entity.OrdonnanceMedicamentId;

public interface OrdonnanceMedicamentRepository extends JpaRepository<OrdonnanceMedicament, OrdonnanceMedicamentId> {

}
