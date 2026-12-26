package com.example.gestion_patient.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion_patient.entity.Patient;
import com.example.gestion_patient.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientProducer patientProducer;

    public PatientService(PatientRepository patientRepository, PatientProducer patientProducer) {
        this.patientRepository = patientRepository;
        this.patientProducer = patientProducer;
    }

    // Ajouter un patient
    public Patient ajouter(Patient patient) {

        Patient patientEnregistre = patientRepository.save(patient);

        patientProducer.envoyerPatient(patientEnregistre.getId());

        return patientEnregistre;
    }

    // Récupérer tous les patients
    public List<Patient> lister() {
        return patientRepository.findAll();
    }

    // Récupérer un patient par son ID
    public Optional<Patient> trouverParId(Long id) {
        return patientRepository.findById(id);
    }

    // Modifier un patient
    public Patient modifier(Long id, Patient nouveauPatient) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable"));

        patient.setNom(nouveauPatient.getNom());
        patient.setPrenom(nouveauPatient.getPrenom());
        patient.setDateNaissance(nouveauPatient.getDateNaissance());
        patient.setSexe(nouveauPatient.getSexe());
        patient.setTelephone(nouveauPatient.getTelephone());
        patient.setEmail(nouveauPatient.getEmail());

        return patientRepository.save(patient);
    }

    // Supprimer un patient
    public void supprimer(Long id) {
        patientRepository.deleteById(id);
    }

    public Optional<Patient> trouverAvecConsultations(Long id) {
        return patientRepository.trouverAvecConsultations(id);
    }
}
