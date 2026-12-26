package com.example.gestion_patient.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_patient.entity.Consultation;
import com.example.gestion_patient.service.ConsultationService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/consultations")
public class ConsultationController {

    private final ConsultationService service;

    public ConsultationController(ConsultationService service) {
        this.service = service;
    }

    @PostMapping
    public Consultation ajouter(
            @RequestBody Consultation consultation,
            @RequestParam Integer idMedecin,
            @RequestParam Integer idEtablissement,
            @RequestParam Long idPatient) {

        return service.ajouter(
                consultation,
                idMedecin,
                idEtablissement,
                idPatient
        );
    }

    @GetMapping
    public List<Consultation> afficherTout() {
        return service.afficherTout();
    }

    @GetMapping("/{id}")
    public Consultation rechercher(@PathVariable Integer id) {
        return service.rechercher(id);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id) {
        service.supprimer(id);
    }
}
