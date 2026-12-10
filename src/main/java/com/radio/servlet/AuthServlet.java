package com.radio.servlet;

import com.radio.dao.AnimateurDAO;
import com.radio.model.Animateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * F6 — Connexion animateur : GET /connexion et POST /connexion (getSingleResult, HttpSession, sendRedirect).
 */
@WebServlet("/connexion")
public class AuthServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final AnimateurDAO animateurDAO = new AnimateurDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("logout".equals(req.getParameter("action"))) {
            HttpSession session = req.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            resp.sendRedirect(req.getContextPath() + "/grille");
            return;
        }
        req.getRequestDispatcher("/connexion.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        String motDePasse = req.getParameter("motDePasse");

        Animateur animateur = animateurDAO.authentifier(
                email != null ? email.trim() : "",
                motDePasse != null ? motDePasse : ""
        );

        if (animateur != null) {
            HttpSession session = req.getSession(true);
            session.setAttribute("animateurId", animateur.getId());
            session.setAttribute("animateurNom", animateur.getNom());
            resp.sendRedirect(req.getContextPath() + "/mes-emissions");
        } else {
            resp.sendRedirect(req.getContextPath() + "/connexion?erreur=1");
        }
    }
}
