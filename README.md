# Tahiti — Tahiti Recommendation System

Ce projet est un **mini système intelligent** permettant de construire automatiquement les offres de séjour pour une
destination de voyage (dans notre cas l'île de Tahiti).
Grâce au système, on peut gérer les données liées à la destination, effectuer des recherches d’informations de
voyage et construire des offres de séjour (avec les excursions organisées) selon les critères du client. Les critères
peuvent être, par exemple, la variation thématique, coût financier, confort, etc.

Ce projet est réalisé dans le cadre de l’atelier intensif du Master IISC, regroupant les UE :

- Gestion de Projet (GP)
- Conception Orientée Objet (COO)
- Bases de Données Avancées (BDA)

---

## 📌 Sommaire

- [Tahiti — Tahiti Recommendation System](#tahiti--tahiti-recommendation-system)
  - [📌 Sommaire](#-sommaire)
  - [🎯 Objectifs du projet](#-objectifs-du-projet)
  - [✨ Fonctionnalités principales](#-fonctionnalités-principales)
    - [Recherche d’informations touristiques](#recherche-dinformations-touristiques)
    - [Construction intelligente d’offres de séjour](#construction-intelligente-doffres-de-séjour)
    - [Gestion avancée des données](#gestion-avancée-des-données)
  - [🏗️ Architecture 4-tiers](#️-architecture-4-tiers)
    - [1. Présentation — webapp/](#1-présentation--webapp)
    - [2. Contrôleur MVC — beans/](#2-contrôleur-mvc--beans)
    - [3. Couche métier — engine/, entity/, complexEntity/, simulation/](#3-couche-métier--engine-entity-complexentity-simulation)
    - [4. Persistance / Base Étendue — agp\_M1\_tahiti/](#4-persistance--base-étendue--agp_m1_tahiti)
  - [🗂️ Organisation des données touristiques](#️-organisation-des-données-touristiques)
    - [Sites touristiques](#sites-touristiques)
    - [Hôtels](#hôtels)
    - [Transports](#transports)
    - [Excursions](#excursions)
  - [🧠 Base de Données Étendue (BDe)](#-base-de-données-étendue-bde)
    - [SQL classique](#sql-classique)
    - [Recherche textuelle Lucene](#recherche-textuelle-lucene)
    - [Requêtes mixtes SQL + Texte](#requêtes-mixtes-sql--texte)
  - [🧩 Structure du projet / Architecture](#-structure-du-projet--architecture)
  - [🚀 Installation \& Déploiement](#-installation--déploiement)
    - [Prérequis](#prérequis)
    - [1. Cloner le dépôt](#1-cloner-le-dépôt)
    - [2. Creer la base de données](#2-creer-la-base-de-données)
    - [3. Déploiement sur le serveur applicatif et lancer](#3-déploiement-sur-le-serveur-applicatif-et-lancer)
  - [🏗️ Design Patterns utilisés](#️-design-patterns-utilisés)
  - [🛠️ Technologies \& Outils utilisés](#️-technologies--outils-utilisés)
  - [🧪 Tests](#-tests)
  - [👥 Auteurs \& Licence](#-auteurs--licence)

---

## 🎯 Objectifs du projet

Développer un système intelligent capable de générer automatiquement plusieurs offres de séjour personnalisées à Tahiti, en fonction des critères exprimés par le client.

Le système combine :

- une architecture logicielle propre et modulaire
- une base relationnelle enrichie par Lucene
- une interface web JSF
- un moteur de génération d’offres basé sur :

  - mots-clés
  - distances
  - coût
  - confort
  - contraintes touristiques

---

## ✨ Fonctionnalités principales

### Recherche d’informations touristiques

Le système permet d’interroger :

- Hôtels
- Sites touristiques
- Excursions
- Transports
- Distances
- Mots-clés présents dans les descriptions de sites

### Construction intelligente d’offres de séjour

Le système génère automatiquement des offres en fonction de critères tels que :

- Mots-clés recherchés dans les descriptions (Lucene)
- Gamme d’hôtels
- Budget global
- Rythme (confort) du séjour
- Nombre et nature des excursions
- Durée et moyens de transport

Chaque offre générée inclut :

✔ Un ensemble d’excursions planifiées
✔ Un ou plusieurs hôtels
✔ Les trajets nécessaires
✔ Le calcul complet du prix total

### Gestion avancée des données

- Indexation textuelle via Lucene
- Requêtes mixtes SQL + Texte
- API interne « Base de Données Étendue » (BDe)

---

## 🏗️ Architecture 4-tiers

```text
[ Présentation (webapp/JSF) ]
           ↓
[ Contrôleur MVC (beans/) ]
           ↓
[ Couche métier (engine/, entity/, complexEntity/, simulation/) ]
           ↓
[ Persistance / API BDe (agp_M1_tahiti/) + SQL + Lucene ]
```

### 1. Présentation — webapp/

- Pages JSF (XHTML)
- CSS et ressources statiques
- Formulaires de recherche et affichage des offres

### 2. Contrôleur MVC — beans/

- ManagedBeans JSF
- Lien entre l’IHM et la logique métier
- Validation des saisies client

### 3. Couche métier — engine/, entity/, complexEntity/, simulation/

- Gestion des entités (Site, Hôtel, Excursion, Transport, Offre, etc.)
- Calcul des offres et optimisation
- Mesure du confort
- Simulation du déroulement du séjour
- Assemblage intelligent des excursions

### 4. Persistance / Base Étendue — agp_M1_tahiti/

Cette partie regroupe toute l’API BDe, notamment :

- Connexion JDBC
- Requêtes SQL
- Exécution des requêtes mixtes SQL + texte
- Indexation Lucene
- Deux plans d’exécution :

  - Plan 1 (séparé, jointure sur clé, tri par score)
  - Plan 2 (filtrage SQL après texte)

---

## 🗂️ Organisation des données touristiques

Le système gère :

### Sites touristiques

- Descriptions textuelles
- Types : historique, loisir
- Mots-clés indexables par Lucene

### Hôtels

- Tous en bord de mer
- Prix variables selon gamme
- Possibilité de changer d’hôtel en cours de séjour

### Transports

- Marche, autobus, bateau
- Coûts et distances
- Trajets : hôtel ⇄ site, site ⇄ site, hôtel ⇄ hôtel

### Excursions

- Séquences de sites + transports
- Maximum 2 par jour
- Temps estimés et effort
- Impact sur le confort

---

## 🧠 Base de Données Étendue (BDe)

La BDe regroupe trois composants :

### SQL classique

- Utilisation standard via JDBC.

### Recherche textuelle Lucene

Chaque site touristique possède :

- une clé primaire dans la table T
- un fichier texte dans un répertoire dédié
- un document indexé Lucene

### Requêtes mixtes SQL + Texte

Décomposées en :

- partie SQL
- partie texte (`WITH ...`)

```sql
SELECT …
FROM …
WHERE …
WITH keywords = "plage bateau"
```

Deux plans d’exécution sont étudiés :

Plan 1

1. Exécution SQL
2. Exécution textuelle
3. Jointure sur la clé
4. Tri selon le score Lucene

Plan 2 (comparatif)

1. Exécution textuelle
2. Filtrage SQL par clé
3. Résultats dans l’ordre Lucene

---

## 🧩 Structure du projet / Architecture

```text
/ (racine)
 ├── src/
    └── main/
        ├── java/
        │   ├── agp_M1_tahiti/        # API BDe (SQL + Lucene)
        │   ├── beans/                # ManagedBeans JSF
        │   ├── complexEntity/        # Entités complexes (excursions, offres)
        │   ├── engine/               # Logique métier (construction des offres)
        │   ├── entity/               # Entités simples (Site, Hotel...)
        │   ├── simulation/           # Modules de simulation
        │   ├── spring/               # Config Spring
        │   └── test/                 # Tests/Main
        │
        └── webapp/                   # Interface web JSF (pages XHTML)
 
└── ddl.sql                           # Modèle relationnel et création BD
```

## 🚀 Installation & Déploiement

### Prérequis
  
- Java JDK 8 ou supérieur  
- IDE Java recommandé (IntelliJ, Eclipse, NetBeans)
- Serveur d’application Java (Tomcat / Payara / WildFly / GlassFish)
- MySQL ou Oracle pour la base relationnelle
- Apache Lucene
- Navigateur web moderne (Chrome, Firefox…)

### 1. Cloner le dépôt

```bash
git clone https://github.com/nchrismant/tahiti_recommendation.git
cd tahiti_recommendation
```

### 2. Creer la base de données

Importer la base de données MySQL à partir du fichier `ddl.sql`.

### 3. Déploiement sur le serveur applicatif et lancer

---

## 🏗️ Design Patterns utilisés

- **DAO (Data Access Object)** :
  - Package : `agp_M1_tahiti` : Séparation nette entre logique métier et persistence, masque JDBC et les accès SQL, facilite le changement de SGBD.

- **Factory Pattern** :
  - Package : `engine/`, `entity/` : Utilisé pour instancier des objets du domaine : création automatique d’Excursions, génération d’Offres, construction des entités complexes.

- **Strategy Pattern** :
  - Package : `agp_M1_tahiti/test` : Utilisé pour permettre plusieurs plans d’exécution dans la Base de Données Étendue (BDe).

- **MVC (Model–View–Controller)**
  - Package : `webapp (View)`, `beans (Controller)`, `entity/engine (Model)` : Structure qui découple parfaitement IHM, contrôleur et logique métier.

- **Builder Pattern** :
  - Package : `complexEntity/`, `simulation/` : Utilisé pour construire des objets complexes avec de nombreux paramètres : construction d’une Excursion, construction d’une Offre complète, simulation d’un Séjour.

- **Facade Pattern** :
  - Package : `engine/` : Expose une interface simplifiée : génération d’offres, calcul de scores, appels combinés SQL + Lucene.

---

## 🛠️ Technologies & Outils utilisés

| Technologie      | Rôle                                                                 |
|------------------|----------------------------------------------------------------------|
| **Java**         | Langage principal pour la logique métier, DAO, services et API BDe   |
| **JSF**          | Framework MVC pour la couche présentation (pages + contrôleurs)      |
| **JDBC**         | Accès à la base relationnelle et exécution des requêtes SQL           |
| **Lucene**       | Moteur d’indexation et recherche textuelle pour la BDe étendue       |
| **MySQL**        | SGBD relationnel pour le stockage des données                        |
| **XHTML**        | Format des pages JSF (Vue)                                           |
| **CSS**          | Mise en forme et style de l’interface web                            |
| **JUnit**   | Framework de tests unitaires                                         |

---

## 🧪 Tests

Le projet utilise **JUnit** pour tester :

- La position en fonction de l'id d'un site, hotel
- Trouver un hotel dans le budget
- Trouver un transport depuis une position

---

## 👥 Auteurs & Licence

- **CHRIQUI Nathan** — Étudiant M1 Informatique, Cergy Paris Université.
- **GHEZIL Achref** — Étudiant M1 Informatique, Cergy Paris Université.
- **KUCHLER Ulysse** — Étudiant M1 Informatique, Cergy Paris Université.
- **LEMARCHAND Jonathan** — Étudiant M1 Informatique, Cergy Paris Université.
- **SAOULI Imad Eddine** — Étudiant M1 Informatique, Cergy Paris Université.

Projet distribué sous licence **Open Source**.
