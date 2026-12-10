<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Détail de l'émission — Radio Étudiante</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 780px; margin: 40px auto; padding: 0 20px; line-height: 1.6; color: #1f2937; }
        h1 { color: #1e3a5f; }
        nav { margin: 20px 0; padding: 12px 16px; background: #f3f4f6; border-radius: 6px; display: flex; gap: 18px; }
        nav a { color: #2563eb; text-decoration: none; font-weight: bold; }
        .card { border: 1px solid #d1d5db; border-radius: 8px; padding: 20px; background: #fafafa; }
        .meta { color: #4b5563; margin-bottom: 12px; }
        .back { display: inline-block; margin-top: 16px; color: #2563eb; font-weight: bold; text-decoration: none; }
    </style>
</head>
<body>
    <h1><c:out value="${emission.titre}"/></h1>

    <nav>
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/grille">Grille de la semaine</a>
        <a href="${pageContext.request.contextPath}/mes-emissions">Mes émissions</a>
    </nav>

    <div class="card">
        <p class="meta">
            <strong>Jour &amp; horaire :</strong> <c:out value="${emission.creneau.jour}"/> de
            <strong><c:out value="${emission.creneau.heure}"/></strong> à <strong><c:out value="${emission.heureFin}"/></strong>
            (${emission.duree} min)<br>
            <strong>Animateur :</strong> <c:out value="${emission.animateur.nom}"/>
            (<c:out value="${emission.animateur.email}"/>)
        </p>
        <h3>Description</h3>
        <p><c:out value="${emission.description}"/></p>
    </div>

    <a class="back" href="${pageContext.request.contextPath}/grille">&larr; Retour à la grille</a>
</body>
</html>
