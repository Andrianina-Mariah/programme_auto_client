package com.example.gestion_patient.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "ordonnance_medicament")
@IdClass(OrdonnanceMedicamentId.class)
public class OrdonnanceMedicament {

    @JsonIgnore
    @Id
    @ManyToOne
    @JoinColumn(name = "id_ordonnance")
    private Ordonnance ordonnance;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_medicament")
    private Medicament medicament;

    @Column(nullable = false)
    private String posologie;

    public OrdonnanceMedicament() {
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
    }

    public Medicament getMedicament() {
        return medicament;
    }

    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
    }

    public String getPosologie() {
        return posologie;
    }

    public void setPosologie(String posologie) {
        this.posologie = posologie;
    }
}
