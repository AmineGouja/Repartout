# Repartout

Repartout est une application web Java de gestion d'interventions de maintenance. Le projet permet de suivre des clients, leurs machines, puis les interventions associees a ces equipements via une interface web JSP/Servlets et une petite API REST.

Ce depot presente un projet complet de type application metier, realise autour d'une architecture Java web classique : modelisation des donnees, persistance JPA, logique serveur, vues JSP et endpoints REST exposes pour des usages techniques.

## Ce que fait l'application

- gestion de clients professionnels
- gestion de machines rattachees a un client
- creation, consultation et suppression d'interventions
- numerotation automatique des interventions par annee
- exposition d'endpoints REST pour consulter les interventions et remonter aux machines et aux clients associes
- integration d'un faux flux de telediagnostic JSON pour enrichir une intervention existante

## Stack technique

- Java 17
- Maven
- Jakarta Servlet / JSP
- JPA / Hibernate
- base H2 en memoire
- Jersey pour l'API REST
- packaging `WAR` pour deploiement sur Tomcat 10

## Competences mises en oeuvre

- conception d'une application web Java structuree en couches
- modelisation objet et relations JPA entre `Client`, `Machine` et `Intervention`
- implementation d'un CRUD serveur avec Servlets et JSP
- exposition de ressources REST en JSON
- traitement d'un fichier JSON externe pour alimenter les donnees metier
- configuration d'un projet Maven web deployable sur un serveur Tomcat

## Architecture du projet

```text
src/main/java/war/model   -> entites metier
src/main/java/war/repo    -> acces aux donnees
src/main/java/war/web     -> controleurs web en Servlets
src/main/java/war/api     -> API REST et DTO
src/main/webapp/WEB-INF   -> vues JSP
src/main/resources        -> configuration JPA
```

## Parcours fonctionnel

Depuis la page d'accueil, l'utilisateur peut acceder a trois espaces :

- `Clients` pour gerer les entreprises clientes
- `Machines` pour rattacher et suivre les equipements
- `Interventions` pour planifier et suivre les demandes de maintenance

L'application expose aussi quelques routes API utiles pour un usage technicien :

- `GET /api/interventions`
- `GET /api/interventions/{id}/machine`
- `GET /api/machines/{id}/client`
- `POST /api/interventions/{id}/telediag?file=telediag-sample.json`

## Lancer le projet en local

### Prerequis

- JDK 17
- Maven 3+
- Tomcat 10

### Demarrage

1. Importer le projet comme projet Maven web.
2. Construire l'application avec Maven.
3. Deployer le fichier WAR sur Tomcat 10.
4. Ouvrir l'application sur :

```text
http://localhost:8080/repartoutProject/
```

### Build Maven

```bash
mvn package
```

## Exemple d'integration telediagnostic

Une fois une intervention creee pour la machine de numero de serie `A312102`, il est possible d'integrer le fichier d'exemple fourni dans le projet :

```bash
curl -X POST "http://localhost:8080/repartoutProject/api/interventions/1/telediag?file=telediag-sample.json"
```

## Ce que ce projet montre a un recruteur

Ce projet met en avant ma capacite a realiser une application Java web complete, de la conception du modele de donnees jusqu'au deploiement d'une application `WAR`, avec une separation claire entre couche metier, persistance, interface web et API REST.

Il montre aussi ma prise en main d'un environnement Java professionnel avec Maven, Tomcat, Hibernate, JPA et Jersey, sur un cas d'usage concret de gestion de maintenance.

## Pistes d'amelioration

- ajouter des tests unitaires et d'integration
- ameliorer l'interface utilisateur
- ajouter l'authentification et des roles
- dockeriser l'application pour faciliter le lancement

