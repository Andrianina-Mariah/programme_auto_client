package com.example.gestion_patient.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_patient.entity.Patient;
import com.example.gestion_patient.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Ajouter un patient
    @PostMapping
    public Patient ajouter(@Valid @RequestBody Patient patient) {
        return patientService.ajouter(patient);
    }

    // Lister les patients
    @GetMapping
    public List<Patient> lister() {
        return patientService.lister();
    }

    // Trouver un patient
    @GetMapping("/{id}")
    public ResponseEntity<Patient> trouver(@PathVariable Long id) {
        return patientService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Trouver un patient avec ses consultations
    @GetMapping("/{id}/consultations")
    public ResponseEntity<Patient> trouverAvecConsultations(@PathVariable Long id) {
        return patientService.trouverAvecConsultations(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier un patient
    @PutMapping("/{id}")
    public Patient modifier(@PathVariable Long id, @RequestBody Patient patient) {
        return patientService.modifier(id, patient);
    }

    // Supprimer un patient
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        patientService.supprimer(id);
    }
}
