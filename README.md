# Gestion de scolarité (Jakarta EE)

Application web de gestion des étudiants, des cours, des inscriptions et des notes, construite sur les standards Jakarta EE, sans Spring.

Projet d'étude de Licence 3 Génie Logiciel (Groupe ISI, Dakar).

## Fonctions

- Registre des étudiants : liste, création, fiche détaillée
- Inscription d'un étudiant à un cours pour une année
- Saisie des notes

## Règles métier

- Un étudiant ne peut pas être inscrit deux fois au même cours la même année : contrôle dans le service et contrainte unique en base
- Une note est comprise entre 0 et 20
- Moyenne annuelle pondérée par les coefficients, puis décision : admis à partir de 10, rattrapage à partir de 8, ajourné en dessous
- Les inscriptions et les notes sont tracées par un intercepteur d'audit

## Technique

- Java 17, Jakarta EE 11
- EJB pour les services, JPA pour la base, CDI et Facelets (JSF) pour les pages
- Couches séparées : `entity`, `dao`, `service`, `bean`
- Maven, livrable `.war`

## Lancer

1. Sur un serveur compatible Jakarta EE 11 (WildFly par exemple), créer une source de données nommée `java:/ScolariteDS`. Les accès à la base restent sur le serveur, pas dans le code.
2. Construire : `./mvnw package`
3. Déployer le fichier `.war` du dossier `target/`.

Les tables se créent au premier démarrage.
