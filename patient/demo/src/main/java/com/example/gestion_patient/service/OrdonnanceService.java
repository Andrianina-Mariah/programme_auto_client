package com.example.gestion_patient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion_patient.entity.Ordonnance;
import com.example.gestion_patient.repository.OrdonnanceRepository;
import com.example.gestion_patient.entity.Consultation;
import com.example.gestion_patient.repository.ConsultationRepository;

@Service
public class OrdonnanceService {

    private final OrdonnanceRepository repository;
    private final ConsultationRepository consultationRepository;

    public OrdonnanceService(OrdonnanceRepository repository, ConsultationRepository consultationRepository) {
        this.repository = repository;
        this.consultationRepository = consultationRepository;
    }

    public Ordonnance ajouter(Ordonnance ordonnance, Integer idConsultation) {

        Consultation consultation = consultationRepository.findById(idConsultation)
                .orElseThrow(() -> new RuntimeException("Consultation introuvable"));

        ordonnance.setConsultation(consultation);
        consultation.setOrdonnance(ordonnance);

        return repository.save(ordonnance);
    }

    public List<Ordonnance> afficherTout() {
        return repository.findAll();
    }

    public Ordonnance rechercher(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ordonnance introuvable"));
    }

    public void supprimer(Integer id) {
        repository.deleteById(id);
    }
}
