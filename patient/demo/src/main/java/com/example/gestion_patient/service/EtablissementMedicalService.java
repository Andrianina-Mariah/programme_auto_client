package com.example.gestion_patient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion_patient.entity.EtablissementMedical;
import com.example.gestion_patient.repository.EtablissementMedicalRepository;

@Service
public class EtablissementMedicalService {

    private final EtablissementMedicalRepository repository;

    public EtablissementMedicalService(EtablissementMedicalRepository repository) {
        this.repository = repository;
    }

    public EtablissementMedical ajouter(EtablissementMedical etablissement) {
        return repository.save(etablissement);
    }

    public List<EtablissementMedical> afficherTout() {
        return repository.findAll();
    }

    public EtablissementMedical rechercher(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Établissement introuvable"));
    }

    public void supprimer(Integer id) {
        repository.deleteById(id);
    }
}
