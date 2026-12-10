# Projet 30 — Radio étudiante : programmes et émissions

Application web Jakarta EE 10 (Servlets, JSP/JSTL, Filtres, JPA/Hibernate, base H2 sur WildFly) permettant aux auditeurs de consulter la grille de la semaine et aux animateurs de gérer leurs émissions sans chevauchement de créneau.

## Prérequis & Construction (Maven)

- Java 17+
- Apache Maven 3.9+
- WildFly 27+ (Jakarta EE 10, datasource H2 `java:jboss/datasources/ExampleDS`)

```bash
mvn clean package
```

Le fichier déployable est généré dans `target/radio-etudiante.war`.

## Fonctionnalités (F1 – F7)

| Réf. | Fonctionnalité | URL & Contrôleur | Détails techniques |
|---|---|---|---|
| **F1** | Grille de la semaine | `GET /grille` (`GrilleServlet`) | Requête JPQL `ORDER BY heure`, `forward()` vers `grille.jsp`, `<c:forEach varStatus>` |
| **F2** | Détail d'une émission | `GET /emission?id=` (`EmissionServlet`) | `em.find()`, `<c:out>` dans `emission.jsp`, `sendError(404)` si absent |
| **F3** | Proposer une émission | `POST /emission` (`EmissionServlet`) | Transaction JPA + `persist()`, PRG (`sendRedirect` vers `/mes-emissions`) |
| **F4** | Mes émissions | `GET /mes-emissions` (`EmissionServlet`) | `sessionScope.animateurId`, `<c:if>`, `forward()` vers `mes-emissions.jsp` |
| **F5** | Modifier un créneau | `POST /emission/modifier` (`EmissionServlet`) | `merge()`, détection de créneau pris/chevauchant + `rollback()`, `sendRedirect()` |
| **F6** | Connexion animateur | `POST /connexion` (`AuthServlet`) | `getSingleResult()`, `HttpSession`, `sendRedirect()` |
| **F7** | Garde animateur & journal | `AuthFiltre`, `JournalFiltre` | `@WebFilter` sur `/emission`, `/emission/*`, `/mes-emissions` et `/*` |

## Comptes animateurs de démonstration

Initialisés automatiquement au démarrage via `DataInitializer` :
- `alice@radio.etu` / `radio123` (Alice Martin)
- `lucas@radio.etu` / `radio123` (Lucas Bernard)

## Points de contrôle (Git)

- `CP1` : Initialisation du projet Maven Jakarta EE 10 (WildFly)
- `CP2` : Entités JPA (`Animateur`, `Creneau`, `Emission`) et `persistence.xml`
- `CP3` : Couche DAO (`JPAUtil`, `AnimateurDAO`, `CreneauDAO`, `EmissionDAO`) et données initiales
- `CP4` : Grille de la semaine (`GrilleServlet` & `grille.jsp`)
- `CP5` : `AuthServlet`, `EmissionServlet` (`F2`, `F3`, `F4`) et PRG
- `CP6` : Modification de créneau avec `rollback()`, `AuthFiltre`, `JournalFiltre` et `LISEZMOI.md`
