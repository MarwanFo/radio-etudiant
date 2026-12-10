<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Mes émissions — Radio Étudiante</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 1020px; margin: 40px auto; padding: 0 20px; line-height: 1.6; color: #1f2937; }
        h1, h2 { color: #1e3a5f; }
        nav { margin: 20px 0; padding: 12px 16px; background: #f3f4f6; border-radius: 6px; display: flex; gap: 18px; align-items: center; }
        nav a { color: #2563eb; text-decoration: none; font-weight: bold; }
        .user-info { margin-left: auto; font-size: 0.9em; }
        table { width: 100%; border-collapse: collapse; margin-top: 16px; }
        th, td { border: 1px solid #d1d5db; padding: 10px 12px; text-align: left; }
        th { background: #1e3a5f; color: #ffffff; }
        .inline-form { display: flex; gap: 8px; align-items: center; margin: 0; }
        .inline-form select { width: auto; margin-top: 0; padding: 6px 8px; }
        .inline-form button { margin-top: 0; padding: 6px 12px; background: #0f766e; font-size: 0.9em; }
        .panel { border: 1px solid #d1d5db; border-radius: 8px; padding: 20px; margin-top: 24px; background: #fafafa; }
        label { display: block; margin-top: 12px; font-weight: bold; }
        input, textarea, select { width: 100%; padding: 8px 10px; margin-top: 4px; box-sizing: border-box; border: 1px solid #cbd5e1; border-radius: 4px; }
        button { margin-top: 16px; padding: 10px 18px; background: #2563eb; color: #fff; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; }
        .ok { background: #dcfce7; color: #166534; border: 1px solid #86efac; padding: 10px 12px; border-radius: 6px; margin-bottom: 14px; }
        .err { background: #fef2f2; color: #991b1b; border: 1px solid #fca5a5; padding: 10px 12px; border-radius: 6px; margin-bottom: 14px; }
    </style>
</head>
<body>
    <h1>Mes émissions</h1>

    <nav>
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/grille">Grille de la semaine</a>
        <a href="${pageContext.request.contextPath}/mes-emissions">Mes émissions</a>
        <c:if test="${not empty sessionScope.animateurId}">
            <span class="user-info">Connecté : <strong><c:out value="${sessionScope.animateurNom}"/></strong></span>
            <a href="${pageContext.request.contextPath}/connexion?action=logout">Déconnexion</a>
        </c:if>
    </nav>

    <c:if test="${param.succes == '1'}">
        <div class="ok">Émission enregistrée avec succès (redirection PRG).</div>
    </c:if>
    <c:if test="${param.succes == 'modif'}">
        <div class="ok">Créneau modifié avec succès (<code>merge()</code> validé).</div>
    </c:if>
    <c:if test="${param.erreur == 'creneau'}">
        <div class="err">Impossible (rollback JPA) : ce créneau est déjà occupé ou chevauche une autre émission.</div>
    </c:if>
    <c:if test="${param.erreur == 'params'}">
        <div class="err">Paramètres invalides.</div>
    </c:if>

    <c:if test="${not empty sessionScope.animateurId}">
        <h2>Émissions programmées</h2>
        <c:choose>
            <c:when test="${empty mesEmissions}">
                <p>Vous n'avez aucune émission programmée.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>Titre</th>
                            <th>Jour</th>
                            <th>Horaire</th>
                            <th>Durée</th>
                            <th>Détail</th>
                            <th>Modifier le créneau (F5)</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="em" items="${mesEmissions}">
                            <tr>
                                <td><c:out value="${em.titre}"/></td>
                                <td><c:out value="${em.creneau.jour}"/></td>
                                <td><c:out value="${em.creneau.heure}"/> - <c:out value="${em.heureFin}"/></td>
                                <td>${em.duree} min</td>
                                <td><a href="${pageContext.request.contextPath}/emission?id=${em.id}">Voir</a></td>
                                <td>
                                    <form class="inline-form" method="post" action="${pageContext.request.contextPath}/emission/modifier">
                                        <input type="hidden" name="emissionId" value="${em.id}">
                                        <select name="nouveauCreneauId" required>
                                            <c:forEach var="c" items="${creneaux}">
                                                <option value="${c.id}" <c:if test="${c.id == em.creneau.id}">selected</c:if>>
                                                    <c:out value="${c.jour}"/> à <c:out value="${c.heure}"/>
                                                    <c:if test="${not c.libre}"> (Occupé)</c:if>
                                                </option>
                                            </c:forEach>
                                        </select>
                                        <button type="submit">Déplacer</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>

        <div class="panel">
            <h2>Proposer une nouvelle émission (F3)</h2>
            <form method="post" action="${pageContext.request.contextPath}/emission">
                <label for="titre">Titre de l'émission</label>
                <input type="text" id="titre" name="titre" required placeholder="Ex: Nocturne Jazz">

                <label for="description">Description</label>
                <textarea id="description" name="description" rows="3" required placeholder="Présentation de l'émission..."></textarea>

                <label for="duree">Durée (minutes)</label>
                <input type="number" id="duree" name="duree" min="15" max="240" step="15" value="60" required>

                <label for="creneauId">Créneau horaire</label>
                <select id="creneauId" name="creneauId" required>
                    <c:forEach var="c" items="${creneaux}">
                        <option value="${c.id}">
                            <c:out value="${c.jour}"/> à <c:out value="${c.heure}"/>
                            <c:if test="${not c.libre}"> (Occupé)</c:if>
                        </option>
                    </c:forEach>
                </select>

                <button type="submit">Proposer l'émission</button>
            </form>
        </div>
    </c:if>
</body>
</html>
