<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Radio Étudiante — Accueil</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 850px; margin: 40px auto; padding: 0 20px; line-height: 1.6; color: #1f2937; }
        h1 { color: #1e3a5f; }
        nav { margin: 20px 0; padding: 12px 16px; background: #f3f4f6; border-radius: 6px; }
        nav a { margin-right: 18px; color: #2563eb; text-decoration: none; font-weight: bold; }
        nav a:hover { text-decoration: underline; }
        .badge { display: inline-block; background: #dcfce7; color: #166534; padding: 4px 10px; border-radius: 4px; font-size: 0.9em; font-weight: bold; }
        .card { border: 1px solid #e5e7eb; border-radius: 6px; padding: 16px; margin-top: 20px; background: #fafafa; }
        .error { border: 1px solid #fca5a5; background: #fef2f2; color: #991b1b; padding: 12px; border-radius: 6px; margin-top: 16px; }
    </style>
</head>
<body>
    <h1>Radio Étudiante — Programmes et Émissions</h1>
    <p><span class="badge">CP6 — Projet complet (F1–F7 : Modifier créneau, AuthFiltre &amp; JournalFiltre)</span></p>

    <nav>
        <a href="${pageContext.request.contextPath}/grille">Grille de la semaine</a>
        <a href="${pageContext.request.contextPath}/mes-emissions">Mes émissions</a>
        <a href="${pageContext.request.contextPath}/connexion">Connexion animateur</a>
    </nav>

    <c:if test="${not empty applicationScope.daoError}">
        <div class="error">
            <strong>Erreur d'initialisation DAO :</strong> <c:out value="${applicationScope.daoError}"/>
        </div>
    </c:if>

    <div class="card">
        <h3>État de la base H2 (chargé via la couche DAO)</h3>
        <ul>
            <li><strong>Animateurs enregistrés :</strong> ${applicationScope.nbAnimateurs}</li>
            <li><strong>Créneaux horaires disponibles/occupés :</strong> ${applicationScope.nbCreneaux}</li>
            <li><strong>Émissions programmées dans la grille :</strong> ${applicationScope.nbEmissions}</li>
        </ul>
    </div>
</body>
</html>
