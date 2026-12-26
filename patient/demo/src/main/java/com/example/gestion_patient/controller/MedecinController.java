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

import com.example.gestion_patient.entity.Medecin;
import com.example.gestion_patient.service.MedecinService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/medecins")
public class MedecinController {

    private final MedecinService service;

    public MedecinController(MedecinService service) {
        this.service = service;
    }

    @PostMapping
    public Medecin ajouter(@RequestBody Medecin medecin) {
        return service.ajouter(medecin);
    }

    @GetMapping
    public List<Medecin> afficherTout() {
        return service.afficherTout();
    }

    @GetMapping("/{id}")
    public Medecin rechercher(@PathVariable Integer id) {
        return service.rechercher(id);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id) {
        service.supprimer(id);
    }
}
