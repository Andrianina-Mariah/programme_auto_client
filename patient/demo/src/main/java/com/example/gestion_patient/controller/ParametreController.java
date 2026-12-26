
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

import com.example.gestion_patient.entity.Parametre;
import com.example.gestion_patient.service.ParametreService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/parametres")
public class ParametreController {

    private final ParametreService service;

    public ParametreController(ParametreService service) {
        this.service = service;
    }

    @PostMapping
    public Parametre ajouter(
            @RequestBody Parametre parametre,
            @RequestParam Integer idConsultation) {

        return service.ajouter(parametre, idConsultation);
    }

    @GetMapping
    public List<Parametre> afficherTout() {
        return service.afficherTout();
    }

    @GetMapping("/{id}")
    public Parametre rechercher(@PathVariable Integer id) {
        return service.rechercher(id);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Integer id) {
        service.supprimer(id);
    }
}
