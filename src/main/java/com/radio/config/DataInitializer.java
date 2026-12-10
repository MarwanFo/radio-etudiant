package com.radio.config;

import com.radio.dao.AnimateurDAO;
import com.radio.dao.CreneauDAO;
import com.radio.dao.EmissionDAO;
import com.radio.model.Animateur;
import com.radio.model.Creneau;
import com.radio.util.JPAUtil;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.time.LocalTime;

@WebListener
public class DataInitializer implements ServletContextListener {

    @PersistenceUnit(unitName = "radioPU")
    private EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        try {
            if (emf != null) {
                JPAUtil.setEntityManagerFactory(emf);
            }

            AnimateurDAO animateurDAO = new AnimateurDAO();
            CreneauDAO creneauDAO = new CreneauDAO();
            EmissionDAO emissionDAO = new EmissionDAO();

            if (animateurDAO.count() == 0) {
                animateurDAO.save(new Animateur("Alice Martin", "alice@radio.etu", "radio123"));
                animateurDAO.save(new Animateur("Lucas Bernard", "lucas@radio.etu", "radio123"));

                creneauDAO.save(new Creneau("Lundi", 1, LocalTime.of(8, 0)));
                creneauDAO.save(new Creneau("Lundi", 1, LocalTime.of(9, 0)));
                creneauDAO.save(new Creneau("Mardi", 2, LocalTime.of(10, 0)));
                creneauDAO.save(new Creneau("Mercredi", 3, LocalTime.of(12, 0)));
                creneauDAO.save(new Creneau("Mercredi", 3, LocalTime.of(14, 0)));
                creneauDAO.save(new Creneau("Jeudi", 4, LocalTime.of(16, 0)));
                creneauDAO.save(new Creneau("Vendredi", 5, LocalTime.of(18, 0)));
                creneauDAO.save(new Creneau("Vendredi", 5, LocalTime.of(20, 0)));
            }

            if (emissionDAO.findAllOrderedByHeure().isEmpty()) {
                var animateurs = animateurDAO.findAll();
                var creneaux = creneauDAO.findAll();
                if (animateurs.size() >= 2 && creneaux.size() >= 7) {
                    Animateur alice = animateurs.get(0);
                    Animateur lucas = animateurs.get(1);

                    emissionDAO.proposerEmission(
                            "Matinale Campus",
                            "Actualités universitaires, météo, agenda étudiant et sélection musicale du matin.",
                            120,
                            creneaux.get(0).getId(),
                            alice.getId()
                    );
                    emissionDAO.proposerEmission(
                            "Tech & Sciences",
                            "Décryptage des innovations numériques et projets des laboratoires étudiants.",
                            60,
                            creneaux.get(2).getId(),
                            lucas.getId()
                    );
                    emissionDAO.proposerEmission(
                            "Forum des Assos",
                            "Rencontres et débats avec les associations culturelles et sportives du campus.",
                            90,
                            creneaux.get(4).getId(),
                            alice.getId()
                    );
                    emissionDAO.proposerEmission(
                            "Session Live Indie",
                            "Concerts acoustiques en direct du studio et découvertes musicales indépendantes.",
                            90,
                            creneaux.get(6).getId(),
                            lucas.getId()
                    );
                }
            }

            ctx.setAttribute("nbAnimateurs", animateurDAO.findAll().size());
            ctx.setAttribute("nbCreneaux", creneauDAO.findAll().size());
            ctx.setAttribute("nbEmissions", emissionDAO.findAllOrderedByHeure().size());
        } catch (Exception e) {
            e.printStackTrace();
            ctx.setAttribute("daoError", e.getClass().getSimpleName() + " : " + e.getMessage());
        }
    }
}
