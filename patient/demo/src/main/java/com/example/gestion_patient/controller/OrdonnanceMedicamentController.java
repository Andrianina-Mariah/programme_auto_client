package com.example.gestion_patient.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_patient.entity.OrdonnanceMedicament;
import com.example.gestion_patient.service.OrdonnanceMedicamentService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/ordonnance-medicaments")
public class OrdonnanceMedicamentController {

    private final OrdonnanceMedicamentService service;

    public OrdonnanceMedicamentController(OrdonnanceMedicamentService service) {
        this.service = service;
    }

    @PostMapping
    public OrdonnanceMedicament ajouter(
            @RequestParam Integer idOrdonnance,
            @RequestParam Integer idMedicament,
            @RequestParam String posologie) {

        return service.ajouter(idOrdonnance, idMedicament, posologie);
    }
}
