<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Grille de la semaine — Radio Étudiante</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 960px; margin: 40px auto; padding: 0 20px; line-height: 1.6; color: #1f2937; }
        h1 { color: #1e3a5f; }
        nav { margin: 20px 0; padding: 12px 16px; background: #f3f4f6; border-radius: 6px; display: flex; gap: 18px; align-items: center; }
        nav a { color: #2563eb; text-decoration: none; font-weight: bold; }
        nav a:hover { text-decoration: underline; }
        .user-info { margin-left: auto; font-size: 0.9em; color: #374151; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #d1d5db; padding: 10px 12px; text-align: left; }
        th { background: #1e3a5f; color: #ffffff; }
        tr.even { background: #f9fafb; }
        tr.odd { background: #ffffff; }
        tr:hover { background: #eff6ff; }
        .btn-detail { color: #2563eb; font-weight: bold; text-decoration: none; }
        .btn-detail:hover { text-decoration: underline; }
        .empty { padding: 16px; background: #fef3c7; border: 1px solid #fcd34d; border-radius: 6px; margin-top: 16px; }
    </style>
</head>
<body>
    <h1>Grille de la semaine</h1>
    <p>Programmes classés par ordre horaire (<code>ORDER BY heure</code>).</p>

    <nav>
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/grille">Grille de la semaine</a>
        <a href="${pageContext.request.contextPath}/mes-emissions">Mes émissions</a>
        <c:choose>
            <c:when test="${not empty sessionScope.animateurId}">
                <span class="user-info">Connecté : <strong><c:out value="${sessionScope.animateurNom}"/></strong></span>
                <a href="${pageContext.request.contextPath}/connexion?action=logout">Déconnexion</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/connexion" style="margin-left: auto;">Connexion animateur</a>
            </c:otherwise>
        </c:choose>
    </nav>

    <c:choose>
        <c:when test="${empty emissions}">
            <div class="empty">Aucune émission programmée pour le moment.</div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Heure</th>
                        <th>Jour</th>
                        <th>Émission</th>
                        <th>Durée</th>
                        <th>Animateur</th>
                        <th>Détail</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="em" items="${emissions}" varStatus="status">
                        <tr class="${status.index % 2 == 0 ? 'even' : 'odd'}">
                            <td>${status.count}</td>
                            <td><strong><c:out value="${em.creneau.heure}"/></strong> - <c:out value="${em.heureFin}"/></td>
                            <td><c:out value="${em.creneau.jour}"/></td>
                            <td><c:out value="${em.titre}"/></td>
                            <td>${em.duree} min</td>
                            <td><c:out value="${em.animateur.nom}"/></td>
                            <td>
                                <a class="btn-detail" href="${pageContext.request.contextPath}/emission?id=${em.id}">
                                    Voir détail
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</body>
</html>
