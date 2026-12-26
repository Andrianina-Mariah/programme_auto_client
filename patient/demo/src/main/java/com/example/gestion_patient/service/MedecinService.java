package com.example.gestion_patient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion_patient.entity.Medecin;
import com.example.gestion_patient.repository.MedecinRepository;

@Service
public class MedecinService {

    private final MedecinRepository repository;

    public MedecinService(MedecinRepository repository) {
        this.repository = repository;
    }

    public Medecin ajouter(Medecin medecin) {
        return repository.save(medecin);
    }

    public List<Medecin> afficherTout() {
        return repository.findAll();
    }

    public Medecin rechercher(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médecin introuvable"));
    }

    public void supprimer(Integer id) {
        repository.deleteById(id);
    }
}
