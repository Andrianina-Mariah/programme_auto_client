package com.example.gestion_patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion_patient.entity.Consultation;

public interface ConsultationRepository extends JpaRepository<Consultation, Integer> {

}
