package com.radio.servlet;

import com.radio.dao.CreneauDAO;
import com.radio.dao.EmissionDAO;
import com.radio.model.Emission;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * F2 (GET /emission?id=), F3 (POST /emission PRG), F4 (GET /mes-emissions), F5 (POST /emission/modifier).
 */
@WebServlet({"/emission", "/mes-emissions", "/emission/modifier"})
public class EmissionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final EmissionDAO emissionDAO = new EmissionDAO();
    private final CreneauDAO creneauDAO = new CreneauDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/mes-emissions".equals(path)) {
            HttpSession session = req.getSession(false);
            Long animateurId = (session != null) ? (Long) session.getAttribute("animateurId") : null;
            if (animateurId == null) {
                resp.sendRedirect(req.getContextPath() + "/connexion?erreur=auth");
                return;
            }
            req.setAttribute("mesEmissions", emissionDAO.findByAnimateurId(animateurId));
            req.setAttribute("creneaux", creneauDAO.findAll());
            req.getRequestDispatcher("/mes-emissions.jsp").forward(req, resp);
            return;
        }

        // F2 — Détail d'une émission : GET /emission?id=
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isBlank()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Identifiant d'émission manquant");
            return;
        }

        try {
            Long id = Long.parseLong(idParam.trim());
            Emission emission = emissionDAO.findById(id);
            if (emission == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Émission introuvable");
                return;
            }
            req.setAttribute("emission", emission);
            req.getRequestDispatcher("/emission.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Identifiant invalide");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession(false);
        Long animateurId = (session != null) ? (Long) session.getAttribute("animateurId") : null;
        if (animateurId == null) {
            resp.sendRedirect(req.getContextPath() + "/connexion?erreur=auth");
            return;
        }

        String path = req.getServletPath();

        if ("/emission/modifier".equals(path)) {
            // F5 — Modifier un créneau : merge() et rollback() si créneau pris ou chevauchant
            String emissionIdParam = req.getParameter("emissionId");
            String nouveauCreneauIdParam = req.getParameter("nouveauCreneauId");
            try {
                Long emissionId = Long.parseLong(emissionIdParam);
                Long nouveauCreneauId = Long.parseLong(nouveauCreneauIdParam);
                boolean ok = emissionDAO.modifierCreneau(emissionId, nouveauCreneauId, animateurId);
                if (ok) {
                    resp.sendRedirect(req.getContextPath() + "/mes-emissions?succes=modif");
                } else {
                    resp.sendRedirect(req.getContextPath() + "/mes-emissions?erreur=creneau");
                }
            } catch (NumberFormatException e) {
                resp.sendRedirect(req.getContextPath() + "/mes-emissions?erreur=params");
            }
            return;
        }

        // F3 — Proposer une émission (PRG : persist() puis sendRedirect vers /mes-emissions)
        String titre = req.getParameter("titre");
        String description = req.getParameter("description");
        String dureeParam = req.getParameter("duree");
        String creneauIdParam = req.getParameter("creneauId");

        try {
            int duree = Integer.parseInt(dureeParam);
            Long creneauId = Long.parseLong(creneauIdParam);
            boolean ok = emissionDAO.proposerEmission(
                    titre != null ? titre.trim() : "",
                    description != null ? description.trim() : "",
                    duree,
                    creneauId,
                    animateurId
            );
            if (ok) {
                resp.sendRedirect(req.getContextPath() + "/mes-emissions?succes=1");
            } else {
                resp.sendRedirect(req.getContextPath() + "/mes-emissions?erreur=creneau");
            }
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/mes-emissions?erreur=params");
        }
    }
}
