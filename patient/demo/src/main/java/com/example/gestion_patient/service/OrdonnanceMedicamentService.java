package com.example.gestion_patient.service;

import org.springframework.stereotype.Service;

import com.example.gestion_patient.entity.Medicament;
import com.example.gestion_patient.entity.Ordonnance;
import com.example.gestion_patient.entity.OrdonnanceMedicament;
import com.example.gestion_patient.repository.MedicamentRepository;
import com.example.gestion_patient.repository.OrdonnanceMedicamentRepository;
import com.example.gestion_patient.repository.OrdonnanceRepository;

@Service
public class OrdonnanceMedicamentService {

    private final OrdonnanceMedicamentRepository repository;
    private final OrdonnanceRepository ordonnanceRepository;
    private final MedicamentRepository medicamentRepository;

    public OrdonnanceMedicamentService(
            OrdonnanceMedicamentRepository repository,
            OrdonnanceRepository ordonnanceRepository,
            MedicamentRepository medicamentRepository) {
        this.repository = repository;
        this.ordonnanceRepository = ordonnanceRepository;
        this.medicamentRepository = medicamentRepository;
    }

    public OrdonnanceMedicament ajouter(
            Integer idOrdonnance,
            Integer idMedicament,
            String posologie) {

        Ordonnance ordonnance = ordonnanceRepository.findById(idOrdonnance)
                .orElseThrow(() -> new RuntimeException("Ordonnance introuvable"));

        Medicament medicament = medicamentRepository.findById(idMedicament)
                .orElseThrow(() -> new RuntimeException("Médicament introuvable"));

        OrdonnanceMedicament association = new OrdonnanceMedicament();
        association.setOrdonnance(ordonnance);
        association.setMedicament(medicament);
        association.setPosologie(posologie);

        return repository.save(association);
    }
}
