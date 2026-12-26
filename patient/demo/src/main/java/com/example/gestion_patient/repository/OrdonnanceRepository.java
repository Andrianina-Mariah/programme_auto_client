package com.example.gestion_patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gestion_patient.entity.Ordonnance;

public interface OrdonnanceRepository extends JpaRepository<Ordonnance, Integer> {

}
