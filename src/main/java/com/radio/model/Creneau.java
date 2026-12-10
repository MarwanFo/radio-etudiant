package com.radio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serializable;
import java.time.LocalTime;

@Entity
@Table(
    name = "creneaux",
    uniqueConstraints = @UniqueConstraint(columnNames = {"jour", "heure"})
)
public class Creneau implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String jour;

    @Column(name = "ordre_jour", nullable = false)
    private int ordreJour;

    @Column(nullable = false)
    private LocalTime heure;

    @OneToOne(mappedBy = "creneau", fetch = FetchType.LAZY)
    private Emission emission;

    public Creneau() {
    }

    public Creneau(String jour, int ordreJour, LocalTime heure) {
        this.jour = jour;
        this.ordreJour = ordreJour;
        this.heure = heure;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJour() {
        return jour;
    }

    public void setJour(String jour) {
        this.jour = jour;
    }

    public int getOrdreJour() {
        return ordreJour;
    }

    public void setOrdreJour(int ordreJour) {
        this.ordreJour = ordreJour;
    }

    public LocalTime getHeure() {
        return heure;
    }

    public void setHeure(LocalTime heure) {
        this.heure = heure;
    }

    public Emission getEmission() {
        return emission;
    }

    public void setEmission(Emission emission) {
        this.emission = emission;
    }

    public boolean isLibre() {
        return emission == null;
    }

    public String getLibelle() {
        return jour + " à " + heure;
    }

    @Override
    public String toString() {
        return "Creneau{id=" + id + ", jour='" + jour + "', heure=" + heure + "}";
    }
}
