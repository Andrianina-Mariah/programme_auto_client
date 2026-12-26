package com.example.gestion_patient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion_patient.entity.Parametre;
import com.example.gestion_patient.entity.Consultation;
import com.example.gestion_patient.repository.ParametreRepository;
import com.example.gestion_patient.repository.ConsultationRepository;

@Service
public class ParametreService {

    private final ParametreRepository repository;
    private final ConsultationRepository consultationRepository;

    public ParametreService(
            ParametreRepository repository,
            ConsultationRepository consultationRepository) {
        this.repository = repository;
        this.consultationRepository = consultationRepository;
    }

    public Parametre ajouter(Parametre parametre, Integer idConsultation) {

        Consultation consultation = consultationRepository.findById(idConsultation)
                .orElseThrow(() -> new RuntimeException("Consultation introuvable"));

        parametre.setConsultation(consultation);
        consultation.setParametre(parametre);

        return repository.save(parametre);
    }

    public List<Parametre> afficherTout() {
        return repository.findAll();
    }

    public Parametre rechercher(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paramètre introuvable"));
    }

    public void supprimer(Integer id) {
        repository.deleteById(id);
    }
}
