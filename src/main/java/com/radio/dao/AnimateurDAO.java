package com.radio.dao;

import com.radio.model.Animateur;
import com.radio.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import java.util.List;

public class AnimateurDAO {

    public Animateur findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Animateur.class, id);
        } finally {
            em.close();
        }
    }

    public List<Animateur> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT a FROM Animateur a ORDER BY a.nom ASC", Animateur.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * F6 — Connexion animateur via getSingleResult().
     */
    public Animateur authentifier(String email, String motDePasse) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT a FROM Animateur a WHERE a.email = :email AND a.motDePasse = :mdp",
                    Animateur.class)
                    .setParameter("email", email)
                    .setParameter("mdp", motDePasse)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public void save(Animateur animateur) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(animateur);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public long count() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(a) FROM Animateur a", Long.class)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }
}
