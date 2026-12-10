package com.radio.dao;

import com.radio.model.Creneau;
import com.radio.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class CreneauDAO {

    public Creneau findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Creneau.class, id);
        } finally {
            em.close();
        }
    }

    public List<Creneau> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT c FROM Creneau c LEFT JOIN FETCH c.emission ORDER BY c.ordreJour ASC, c.heure ASC",
                    Creneau.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public void save(Creneau creneau) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(creneau);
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
}
