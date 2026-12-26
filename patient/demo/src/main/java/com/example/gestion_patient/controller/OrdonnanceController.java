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

import com.example.gestion_patient.entity.Ordonnance;
import com.example.gestion_patient.service.OrdonnanceService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/ordonnances")
public class OrdonnanceController {

    private final OrdonnanceService service;

    public OrdonnanceController(OrdonnanceService service) {
        this.service = service;
    }

    @PostMapping
    public Ordonnance ajouter(
            @RequestBody Ordonnance ordonnance,
            @RequestParam Integer idConsultation) {

        return service.ajouter(ordonnance, idConsultation);
    }

    @GetMapping
    public List<Ordonnance> afficherTout() {
        return service.afficherTout();
    }

    @GetMapping("/{id}")
    public Ordonnance rechercher(@PathVariable Integer id) {
        return service.rechercher(id);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id) {
        service.supprimer(id);
    }
}
