<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Radio Étudiante — Accueil</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 800px; margin: 40px auto; padding: 0 20px; line-height: 1.6; }
        h1 { color: #1e3a5f; }
        nav a { margin-right: 15px; color: #2563eb; text-decoration: none; font-weight: bold; }
        nav a:hover { text-decoration: underline; }
        .badge { display: inline-block; background: #e0f2fe; color: #0369a1; padding: 4px 10px; border-radius: 4px; font-size: 0.9em; }
    </style>
</head>
<body>
    <h1>Radio Étudiante — Programmes et Émissions</h1>
    <p><span class="badge">CP2 — Entités JPA (Animateur, Creneau, Emission) &amp; H2 opérationnelles</span></p>
    <p>Bienvenue sur le portail de la radio étudiante.</p>
    <nav>
        <a href="${pageContext.request.contextPath}/grille">Grille de la semaine</a>
        <a href="${pageContext.request.contextPath}/mes-emissions">Mes émissions</a>
        <a href="${pageContext.request.contextPath}/connexion">Connexion animateur</a>
    </nav>
</body>
</html>
