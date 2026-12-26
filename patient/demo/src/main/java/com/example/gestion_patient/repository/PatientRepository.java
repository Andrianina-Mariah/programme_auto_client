package com.example.gestion_patient.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.gestion_patient.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("SELECT DISTINCT p FROM Patient p LEFT JOIN FETCH p.consultations WHERE p.id = :id")
    Optional<Patient> trouverAvecConsultations(@Param("id") Long id);
}
