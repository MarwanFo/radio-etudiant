package com.radio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalTime;

@Entity
@Table(name = "emissions")
public class Emission implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titre;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private int duree;

    @OneToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "creneau_id", nullable = false, unique = true)
    private Creneau creneau;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "animateur_id", nullable = false)
    private Animateur animateur;

    public Emission() {
    }

    public Emission(String titre, String description, int duree, Creneau creneau, Animateur animateur) {
        this.titre = titre;
        this.description = description;
        this.duree = duree;
        this.creneau = creneau;
        this.animateur = animateur;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public Creneau getCreneau() {
        return creneau;
    }

    public void setCreneau(Creneau creneau) {
        this.creneau = creneau;
    }

    public Animateur getAnimateur() {
        return animateur;
    }

    public void setAnimateur(Animateur animateur) {
        this.animateur = animateur;
    }

    public LocalTime getHeureFin() {
        if (creneau != null && creneau.getHeure() != null) {
            return creneau.getHeure().plusMinutes(duree);
        }
        return null;
    }

    @Override
    public String toString() {
        return "Emission{id=" + id + ", titre='" + titre + "', duree=" + duree + "}";
    }
}
