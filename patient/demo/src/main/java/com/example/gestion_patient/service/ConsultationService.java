package com.example.gestion_patient.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestion_patient.entity.Consultation;
import com.example.gestion_patient.repository.ConsultationRepository;
import com.example.gestion_patient.repository.MedecinRepository;
import com.example.gestion_patient.repository.EtablissementMedicalRepository;
import com.example.gestion_patient.repository.PatientRepository;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final MedecinRepository medecinRepository;
    private final EtablissementMedicalRepository etablissementRepository;
    private final PatientRepository patientRepository;

    public ConsultationService(
            ConsultationRepository consultationRepository,
            MedecinRepository medecinRepository,
            EtablissementMedicalRepository etablissementRepository,
            PatientRepository patientRepository) {

        this.consultationRepository = consultationRepository;
        this.medecinRepository = medecinRepository;
        this.etablissementRepository = etablissementRepository;
        this.patientRepository = patientRepository;
    }

    public List<Consultation> afficherTout() {
        return consultationRepository.findAll();
    }

    public Consultation rechercher(Integer id) {
        return consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation introuvable"));
    }

    @Transactional
    public Consultation ajouter(
            Consultation consultation,
            Integer idMedecin,
            Integer idEtablissement,
            Long idPatient) {

        consultation.setMedecin(
                medecinRepository.findById(idMedecin)
                        .orElseThrow(() -> new RuntimeException("Médecin introuvable"))
        );

        consultation.setEtablissement(
            etablissementRepository.findById(idEtablissement)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable"))
        );

        consultation.setPatient(
                patientRepository.findById(idPatient)
                        .orElseThrow(() -> new RuntimeException("Patient introuvable"))
        );

        return consultationRepository.save(consultation);
    }

    public void supprimer(Integer id) {
        consultationRepository.deleteById(id);
    }
}
