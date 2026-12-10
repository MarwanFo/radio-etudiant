package com.radio.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * F7 — Garde animateur : protège les routes d'émission (/emission, /emission/*, /mes-emissions).
 * Les consultations publiques GET /emission?id=... restent accessibles aux auditeurs (F2).
 */
@WebFilter(filterName = "AuthFiltre", urlPatterns = {"/emission", "/emission/*", "/mes-emissions"})
public class AuthFiltre implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getServletPath();
        boolean isPublicDetail = "/emission".equals(path) && "GET".equalsIgnoreCase(req.getMethod());

        if (!isPublicDetail) {
            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("animateurId") == null) {
                System.out.println("[AuthFiltre] Accès refusé (non authentifié) -> redirection vers /connexion : "
                        + req.getMethod() + " " + req.getRequestURI());
                resp.sendRedirect(req.getContextPath() + "/connexion?erreur=auth");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
