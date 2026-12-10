package com.radio.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javax.naming.InitialContext;
import javax.naming.NamingException;

public final class JPAUtil {

    private static final String JNDI_EMF = "java:jboss/radioEMF";
    private static final String PU_NAME = "radioPU";
    private static volatile EntityManagerFactory emf;

    private JPAUtil() {
    }

    public static void setEntityManagerFactory(EntityManagerFactory factory) {
        if (factory != null) {
            emf = factory;
        }
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            synchronized (JPAUtil.class) {
                if (emf == null) {
                    try {
                        emf = (EntityManagerFactory) new InitialContext().lookup(JNDI_EMF);
                    } catch (NamingException e) {
                        emf = Persistence.createEntityManagerFactory(PU_NAME);
                    }
                }
            }
        }
        return emf;
    }

    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }
}
