package com.radio.servlet;

import com.radio.dao.EmissionDAO;
import com.radio.model.Emission;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * F1 — Grille de la semaine : GET /grille -> forward() vers grille.jsp.
 */
@WebServlet("/grille")
public class GrilleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final EmissionDAO emissionDAO = new EmissionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Emission> emissions = emissionDAO.findAllOrderedByHeure();
        req.setAttribute("emissions", emissions);
        req.getRequestDispatcher("/grille.jsp").forward(req, resp);
    }
}
