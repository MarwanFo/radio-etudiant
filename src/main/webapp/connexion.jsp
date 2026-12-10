<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion animateur — Radio Étudiante</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 520px; margin: 40px auto; padding: 0 20px; line-height: 1.6; color: #1f2937; }
        h1 { color: #1e3a5f; }
        nav { margin: 20px 0; padding: 12px 16px; background: #f3f4f6; border-radius: 6px; display: flex; gap: 18px; }
        nav a { color: #2563eb; text-decoration: none; font-weight: bold; }
        form { border: 1px solid #d1d5db; padding: 20px; border-radius: 8px; background: #fafafa; }
        label { display: block; margin-top: 12px; font-weight: bold; }
        input { width: 100%; padding: 8px 10px; margin-top: 4px; box-sizing: border-box; border: 1px solid #cbd5e1; border-radius: 4px; }
        button { margin-top: 18px; padding: 10px 18px; background: #2563eb; color: #fff; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; }
        button:hover { background: #1d4ed8; }
        .error { background: #fef2f2; color: #991b1b; border: 1px solid #fca5a5; padding: 10px 12px; border-radius: 6px; margin-bottom: 14px; }
        .hint { margin-top: 18px; padding: 12px; background: #eff6ff; border: 1px solid #bfdbfe; border-radius: 6px; font-size: 0.9em; }
    </style>
</head>
<body>
    <h1>Connexion animateur</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/grille">Grille de la semaine</a>
    </nav>

    <c:if test="${param.erreur == '1'}">
        <div class="error">Email ou mot de passe incorrect.</div>
    </c:if>
    <c:if test="${param.erreur == 'auth'}">
        <div class="error">Veuillez vous connecter pour accéder à votre espace animateur.</div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/connexion">
        <label for="email">Adresse email</label>
        <input type="email" id="email" name="email" required placeholder="alice@radio.etu">

        <label for="motDePasse">Mot de passe</label>
        <input type="password" id="motDePasse" name="motDePasse" required placeholder="radio123">

        <button type="submit">Se connecter</button>
    </form>

    <div class="hint">
        <strong>Comptes de démonstration :</strong><br>
        • <code>alice@radio.etu</code> / <code>radio123</code><br>
        • <code>lucas@radio.etu</code> / <code>radio123</code>
    </div>
</body>
</html>
