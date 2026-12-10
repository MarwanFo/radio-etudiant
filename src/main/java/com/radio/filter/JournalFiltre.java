package com.radio.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * F7 — Journal des requêtes HTTP sur /* dans la console serveur.
 */
@WebFilter(filterName = "JournalFiltre", urlPatterns = {"/*"})
public class JournalFiltre implements Filter {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        long debut = System.currentTimeMillis();
        try {
            chain.doFilter(request, response);
        } finally {
            long dureeMs = System.currentTimeMillis() - debut;
            String query = req.getQueryString() != null ? "?" + req.getQueryString() : "";
            System.out.printf("[JournalFiltre] %s | %s %s%s -> HTTP %d (%d ms)%n",
                    LocalDateTime.now().format(FMT),
                    req.getMethod(),
                    req.getRequestURI(),
                    query,
                    resp.getStatus(),
                    dureeMs);
        }
    }
}
