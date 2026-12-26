package com.example.gestion_patient.entity;

import java.io.Serializable;
import java.util.Objects;

public class OrdonnanceMedicamentId implements Serializable {

    private Integer ordonnance;
    private Integer medicament;

    public OrdonnanceMedicamentId() {
    }

    public OrdonnanceMedicamentId(Integer ordonnance, Integer medicament) {
        this.ordonnance = ordonnance;
        this.medicament = medicament;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrdonnanceMedicamentId)) return false;

        OrdonnanceMedicamentId that = (OrdonnanceMedicamentId) o;

        return Objects.equals(ordonnance, that.ordonnance)
                && Objects.equals(medicament, that.medicament);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ordonnance, medicament);
    }
}
