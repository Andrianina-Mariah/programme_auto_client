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

import com.example.gestion_patient.entity.EtablissementMedical;
import com.example.gestion_patient.service.EtablissementMedicalService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/etablissements")
public class EtablissementMedicalController {

    private final EtablissementMedicalService service;

    public EtablissementMedicalController(EtablissementMedicalService service) {
        this.service = service;
    }

    @PostMapping
    public EtablissementMedical ajouter(@RequestBody EtablissementMedical etablissement) {
        return service.ajouter(etablissement);
    }

    @GetMapping
    public List<EtablissementMedical> afficherTout() {
        return service.afficherTout();
    }

    @GetMapping("/{id}")
    public EtablissementMedical rechercher(@PathVariable Integer id) {
        return service.rechercher(id);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id) {
        service.supprimer(id);
    }
}
