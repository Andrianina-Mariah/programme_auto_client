package com.example.gestion_patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gestion_patient.entity.Medicament;

public interface MedicamentRepository extends JpaRepository<Medicament, Integer> {

}
