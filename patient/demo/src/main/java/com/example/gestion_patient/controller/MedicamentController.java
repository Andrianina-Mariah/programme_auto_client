package com.example.gestion_patient.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_patient.entity.Medicament;
import com.example.gestion_patient.service.MedicamentService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/medicaments")
public class MedicamentController {

    private final MedicamentService service;

    public MedicamentController(MedicamentService service) {
        this.service = service;
    }

    @PostMapping
    public Medicament ajouter(@RequestBody Medicament medicament) {
        return service.ajouter(medicament);
    }

    @GetMapping
    public List<Medicament> afficherTout() {
        return service.afficherTout();
    }

    @GetMapping("/{id}")
    public Medicament rechercher(@PathVariable Integer id) {
        return service.rechercher(id);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id) {
        service.supprimer(id);
    }
}
