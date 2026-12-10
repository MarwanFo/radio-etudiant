package com.radio.dao;

import com.radio.model.Animateur;
import com.radio.model.Creneau;
import com.radio.model.Emission;
import com.radio.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.FlushModeType;
import java.time.LocalTime;
import java.util.List;

public class EmissionDAO {

    /**
     * F1 — Grille de la semaine : JPQL ORDER BY heure.
     */
    public List<Emission> findAllOrderedByHeure() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT e FROM Emission e JOIN FETCH e.creneau JOIN FETCH e.animateur ORDER BY e.creneau.heure ASC, e.creneau.ordreJour ASC",
                    Emission.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * F2 — Détail d'une émission via find().
     */
    public Emission findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Emission.class, id);
        } finally {
            em.close();
        }
    }

    /**
     * F4 — Mes émissions d'un animateur connecté.
     */
    public List<Emission> findByAnimateurId(Long animateurId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT e FROM Emission e JOIN FETCH e.creneau JOIN FETCH e.animateur WHERE e.animateur.id = :animateurId ORDER BY e.creneau.heure ASC, e.creneau.ordreJour ASC",
                    Emission.class)
                    .setParameter("animateurId", animateurId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * F3 — Proposer une émission : transaction + persist(), sans chevauchement.
     */
    public boolean proposerEmission(String titre, String description, int duree, Long creneauId, Long animateurId) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Creneau creneau = em.find(Creneau.class, creneauId);
            Animateur animateur = em.find(Animateur.class, animateurId);

            if (creneau == null || animateur == null || duree <= 0) {
                tx.rollback();
                return false;
            }

            if (hasChevauchement(em, creneau, duree, null)) {
                tx.rollback();
                return false;
            }

            Emission emission = new Emission(titre, description, duree, creneau, animateur);
            em.persist(emission);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            return false;
        } finally {
            em.close();
        }
    }

    /**
     * F5 — Modifier un créneau : merge() et rollback() si créneau déjà pris ou chevauchant.
     */
    public boolean modifierCreneau(Long emissionId, Long nouveauCreneauId, Long animateurId) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.setFlushMode(FlushModeType.COMMIT);

            Emission emission = em.find(Emission.class, emissionId);
            Creneau nouveauCreneau = em.find(Creneau.class, nouveauCreneauId);

            if (emission == null || nouveauCreneau == null
                    || !emission.getAnimateur().getId().equals(animateurId)) {
                tx.rollback();
                return false;
            }

            boolean creneauPrisOuChevauchant = hasChevauchement(
                    em, nouveauCreneau, emission.getDuree(), emission.getId());

            em.detach(emission);
            emission.setCreneau(nouveauCreneau);
            em.merge(emission);

            if (creneauPrisOuChevauchant) {
                tx.rollback();
                return false;
            }

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            return false;
        } finally {
            em.close();
         }
    }

    /**
     * Vérifie si un créneau est déjà occupé ou si la tranche [heure, heure + duree) chevauche
     * une autre émission le même jour.
     */
    private boolean hasChevauchement(EntityManager em, Creneau cible, int dureeMinutes, Long excludeEmissionId) {
        List<Emission> emissionsMemeJour = em.createQuery(
                "SELECT e FROM Emission e JOIN FETCH e.creneau WHERE e.creneau.jour = :jour",
                Emission.class)
                .setParameter("jour", cible.getJour())
                .getResultList();

        LocalTime debutNouveau = cible.getHeure();
        LocalTime finNouveau = debutNouveau.plusMinutes(dureeMinutes);

        for (Emission existante : emissionsMemeJour) {
            if (excludeEmissionId != null && existante.getId().equals(excludeEmissionId)) {
                continue;
            }
            if (existante.getCreneau().getId().equals(cible.getId())) {
                return true;
            }
            LocalTime debutExistant = existante.getCreneau().getHeure();
            LocalTime finExistant = debutExistant.plusMinutes(existante.getDuree());
            if (debutNouveau.isBefore(finExistant) && debutExistant.isBefore(finNouveau)) {
                return true;
            }
        }
        return false;
    }
}
