package com.example.gestion_patient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion_patient.entity.Medicament;
import com.example.gestion_patient.repository.MedicamentRepository;

@Service
public class MedicamentService {

    private final MedicamentRepository repository;

    public MedicamentService(MedicamentRepository repository) {
        this.repository = repository;
    }

    public Medicament ajouter(Medicament medicament) {
        return repository.save(medicament);
    }

    public List<Medicament> afficherTout() {
        return repository.findAll();
    }

    public Medicament rechercher(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médicament introuvable"));
    }

    public void supprimer(Integer id) {
        repository.deleteById(id);
    }
}
