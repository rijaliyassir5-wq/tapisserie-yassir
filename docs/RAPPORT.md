# RAPPORT DE PROJET DE FIN D'ÉTUDES

---

**Titre du projet :** Tapisserie App — Système de gestion de commandes de tapisserie avec assistant IA

**Filière :** Génie Logiciel / Développement d'Applications

**Année académique :** 2025–2026

**Présenté par :** *(Nom de l'étudiant)*

**Encadrant :** *(Nom de l'encadrant)*

**Établissement :** *(Nom de l'établissement)*

---

## Résumé

Ce projet de fin d'études présente la conception et la réalisation de **Tapisserie App**, une solution numérique complète destinée à moderniser et digitaliser le processus de commande de tapisserie d'intérieur. Le système se compose d'une application mobile Android permettant au client de photographier sa pièce, de saisir les dimensions, de partager sa localisation GPS et de communiquer avec le support, d'un backend REST développé avec Spring Boot 3 assurant toute la logique métier et la sécurité via JWT, et d'un tableau de bord React permettant à l'administrateur de gérer les demandes, envoyer des offres et répondre aux clients. Un assistant léger basé sur l'API OpenAI (modèle gpt-4o-mini) complète la solution en proposant des suggestions de décoration contextuelles. L'ensemble est conteneurisé avec Docker Compose pour un déploiement reproductible.

**Mots-clés :** Android, Spring Boot, React, JWT, PostgreSQL, OpenAI, Docker, tapisserie, MVVM, REST API.

---

## Abstract

This final-year project presents the design and development of **Tapisserie App**, a complete digital solution aimed at modernising the interior tapestry ordering process. The system consists of an Android mobile application enabling clients to photograph their room, enter dimensions, share their GPS location, and communicate with support; a Spring Boot 3 REST backend handling all business logic and JWT-based security; and a React admin dashboard for managing requests, sending offers, and chatting with clients. A lightweight AI assistant powered by the OpenAI API (gpt-4o-mini model) rounds out the solution by providing contextual decoration suggestions. The entire stack is containerised with Docker Compose for reproducible deployment.

**Keywords:** Android, Spring Boot, React, JWT, PostgreSQL, OpenAI, Docker, tapestry, MVVM, REST API.

---

## Remerciements

*Nous tenons à remercier sincèrement notre encadrant pour ses précieux conseils et sa disponibilité tout au long de ce projet. Nos remerciements vont également au corps enseignant de notre établissement pour la formation dispensée, ainsi qu'à nos familles et amis pour leur soutien indéfectible.*

---

## Table des matières

1. [Chapitre 1 — Contexte Général](#chapitre-1--contexte-général)
   - 1.1 Introduction
   - 1.2 Problématique
   - 1.3 Solution proposée
   - 1.4 Objectifs du projet
   - 1.5 Périmètre et limites
2. [Chapitre 2 — Analyse et Conception](#chapitre-2--analyse-et-conception)
   - 2.1 Besoins fonctionnels
   - 2.2 Besoins non fonctionnels
   - 2.3 Diagrammes UML
3. [Chapitre 3 — Étude Technique](#chapitre-3--étude-technique)
   - 3.1 Technologies utilisées
   - 3.2 Architecture globale
   - 3.3 Architecture mobile (MVVM)
   - 3.4 Architecture backend
   - 3.5 Sécurité
   - 3.6 Modèle de données
4. [Chapitre 4 — Réalisation](#chapitre-4--réalisation)
   - 4.1 Environnement de travail et outils
   - 4.2 Présentation des interfaces
   - 4.3 L'API REST
   - 4.4 Intégration OpenAI
   - 4.5 Intégration GPS et Google Maps
   - 4.6 Le système de chat
   - 4.7 Le dashboard administrateur
   - 4.8 Déploiement Docker
   - 4.9 Tests
5. [Conclusion](#conclusion)
6. [Bibliographie / Webographie](#bibliographie--webographie)

---

## Chapitre 1 — Contexte Général

### 1.1 Introduction

Le secteur de la décoration intérieure, et plus particulièrement celui de la tapisserie murale, reste largement tributaire de processus manuels et informels : appels téléphoniques, déplacements physiques pour mesurer les pièces, échanges de photos par messagerie instantanée, et devis rédigés à la main. Cette organisation artisanale engendre des délais importants, des erreurs de mesure, une traçabilité insuffisante et une expérience client peu valorisante.

Dans ce contexte, la digitalisation de la relation entre le client et le prestataire de tapisserie constitue une opportunité concrète d'amélioration. Ce projet de fin d'études propose une solution applicative complète permettant d'automatiser et de fluidifier l'ensemble du cycle de commande, depuis la prise de photo de la pièce jusqu'à la confirmation de livraison.

### 1.2 Problématique

Le processus traditionnel de commande de tapisserie souffre de plusieurs lacunes identifiées :

- **Manque de traçabilité :** les échanges se font par téléphone ou messagerie généraliste ; il n'existe pas d'historique centralisé des demandes.
- **Risques d'erreurs :** les dimensions sont communiquées oralement ou par écrit sans vérification, ce qui peut conduire à des commandes incorrectes.
- **Délais de réponse longs :** l'absence d'outil dédié ralentit le traitement des demandes et la transmission des offres.
- **Absence de visibilité client :** le client ne sait pas où en est sa commande et doit rappeler pour obtenir une mise à jour.
- **Inefficacité administrative :** l'artisan ou le gérant doit gérer manuellement plusieurs canaux simultanément (téléphone, email, WhatsApp).

La problématique centrale est donc : **Comment concevoir et réaliser un système numérique intégré qui permette à un client de soumettre une demande de tapisserie complète (photo, dimensions, localisation) depuis son smartphone, et à un administrateur de la traiter efficacement depuis un tableau de bord web ?**

### 1.3 Solution proposée

**Tapisserie App** est un système trois-tiers composé de :

1. **Une application mobile Android** (Java, MVVM) qui guide le client étape par étape : authentification, capture photo de la pièce via CameraX, saisie des dimensions, partage optionnel de la position GPS, consultation de ses demandes et de leur statut, réception et acceptation des offres, chat avec le support, et accès aux suggestions de décoration générées par l'IA.

2. **Un backend Spring Boot 3** exposant une API REST sécurisée par JWT, qui centralise toute la logique métier : gestion des utilisateurs, des demandes, des offres, des messages et du stockage de fichiers. Il intègre également un module d'intelligence artificielle s'appuyant sur l'API OpenAI pour proposer des suggestions de tapisserie adaptées au contexte (type de pièce, couleur souhaitée, dimensions).

3. **Un tableau de bord React** (Vite + Material UI) réservé à l'administrateur, permettant de visualiser l'ensemble des clients et des demandes, de changer les statuts, d'envoyer des offres commerciales, de dialoguer avec les clients via le chat intégré, et de visualiser la localisation GPS de chaque demande via une carte Google Maps embarquée.

### 1.4 Objectifs du projet

Les objectifs du projet sont les suivants :

- **Objectif principal :** Réaliser un système fonctionnel de bout en bout permettant à un client de commander de la tapisserie et à un administrateur de traiter ces commandes.
- **Objectif technique :** Maîtriser une stack technologique moderne et industrielle (Android, Spring Boot, React, PostgreSQL, Docker, JWT).
- **Objectif qualité :** Garantir la sécurité des données (authentification JWT, hachage BCrypt, CORS), la robustesse de l'API (validation des entrées, gestion d'erreurs) et la maintenabilité du code (architecture en couches, DTOs, séparation des responsabilités).
- **Objectif innovation :** Intégrer une fonctionnalité d'intelligence artificielle légère pour enrichir l'expérience utilisateur avec des suggestions de décoration personnalisées.
- **Objectif DevOps :** Mettre en place un pipeline de déploiement conteneurisé avec Docker Compose, reproductible en une seule commande.

### 1.5 Périmètre et limites

**Dans le périmètre :**
- Inscription et authentification des clients
- Soumission de demandes avec photo, dimensions, type de pièce et GPS
- Gestion complète du cycle de vie d'une demande (PENDING → VALIDATED → IN_DELIVERY → COMPLETED)
- Système d'offres commerciales avec acceptation/refus par le client
- Messagerie bidirectionnelle client-administrateur avec support des images
- Suggestions de décoration par IA (OpenAI gpt-4o-mini, avec fallback local)
- Dashboard administrateur complet
- Déploiement Docker Compose

**Hors périmètre :**
- Paiement en ligne
- Notifications push en temps réel (le chat utilise un polling toutes les 4 secondes)
- Analyse d'image par vision par ordinateur
- Application iOS
- Gestion multi-agences / multi-artisans

---

## Chapitre 2 — Analyse et Conception

### 2.1 Besoins fonctionnels

#### 2.1.1 Besoins du Client (rôle CLIENT)

| # | Besoin fonctionnel |
|---|--------------------|
| BF-C01 | S'inscrire en fournissant nom complet, email, mot de passe, téléphone et adresse |
| BF-C02 | Se connecter avec email et mot de passe ; recevoir un token JWT |
| BF-C03 | Consulter et modifier son profil (PUT /api/users/me) |
| BF-C04 | Prendre une photo de la pièce depuis l'application (CameraX) ou en choisir une depuis la galerie |
| BF-C05 | Uploader l'image au backend et obtenir son URL publique |
| BF-C06 | Saisir les dimensions de la pièce (largeur, longueur, hauteur en mètres) |
| BF-C07 | Choisir le type de pièce parmi : salon, chambre, cuisine, bureau |
| BF-C08 | Partager sa position GPS (latitude, longitude via FusedLocationProvider) — optionnel |
| BF-C09 | Soumettre une demande complète au backend |
| BF-C10 | Consulter la liste de ses demandes et leur statut en temps réel |
| BF-C11 | Consulter le détail d'une demande (photo, dimensions, offres associées) |
| BF-C12 | Recevoir une offre commerciale de l'administrateur (prix, délai, description) |
| BF-C13 | Accepter ou refuser une offre |
| BF-C14 | Envoyer et recevoir des messages texte et images avec le support |
| BF-C15 | Obtenir une suggestion de décoration IA (type de tapisserie, couleurs recommandées) |

#### 2.1.2 Besoins de l'Administrateur (rôle ADMIN)

| # | Besoin fonctionnel |
|---|--------------------|
| BF-A01 | Se connecter avec les identifiants administrateur |
| BF-A02 | Accéder au tableau de bord avec les statistiques globales (nombre de clients, demandes totales, en attente, terminées) |
| BF-A03 | Consulter la liste complète de tous les clients enregistrés |
| BF-A04 | Consulter la liste de toutes les demandes (tous clients confondus) |
| BF-A05 | Consulter le détail d'une demande : photo, dimensions, type de pièce, informations client, localisation GPS sur carte |
| BF-A06 | Modifier le statut d'une demande (PENDING → VALIDATED → IN_DELIVERY → COMPLETED) |
| BF-A07 | Créer et envoyer une proposition commerciale à un client (prix en MAD, délai de livraison, description) |
| BF-A08 | Consulter l'état des offres envoyées (SENT, ACCEPTED, REJECTED) |
| BF-A09 | Accéder à la messagerie et visualiser toutes les conversations clients |
| BF-A10 | Répondre aux messages des clients (texte et image) |
| BF-A11 | Ouvrir la conversation d'un client directement depuis la page de détail de sa demande |

### 2.2 Besoins non fonctionnels

#### 2.2.1 Sécurité
- L'authentification repose sur des tokens JWT (HMAC-SHA256) générés par le `JwtService` et vérifiés à chaque requête par le `JwtAuthFilter`.
- Les mots de passe sont stockés exclusivement sous forme de hachés BCrypt (jamais en clair).
- Les endpoints sensibles sont protégés par annotation `@PreAuthorize("hasRole('ADMIN')")`.
- La configuration CORS autorise explicitement les origines du frontend en développement et en production.
- Les données utilisateur ne sont jamais renvoyées avec le champ `password`.
- La clé secrète JWT doit être changée en production (variable d'environnement `APP_JWT_SECRET`).

#### 2.2.2 Performance
- Les requêtes JPA utilisent `FetchType.EAGER` uniquement pour les associations légères (User dans Request, Request dans Offer).
- Des index PostgreSQL sont définis sur les clés étrangères (`idx_requests_user`, `idx_messages_sender`, `idx_messages_receiver`, `idx_offers_request`) pour accélérer les requêtes filtrées.
- Le polling du chat est limité à une fréquence de 4 secondes côté frontend pour éviter la surcharge.
- L'appel OpenAI est asynchrone du point de vue de l'application (aucun timeout bloquant l'UX principale) et dispose d'un fallback local instantané.

#### 2.2.3 Ergonomie
- L'application mobile suit les principes Material Design 3 avec des layouts XML épurés et des RecyclerViews fluides.
- Le dashboard React utilise Material UI v5 avec une navigation latérale claire.
- Les statuts sont représentés par des Chips colorés pour une lecture rapide.
- Les messages d'erreur et de succès sont présentés via des composants Alert non intrusifs.

#### 2.2.4 Portabilité
- L'application mobile cible Android 8.0+ (API level 26 minimum), couvrant la grande majorité du parc mondial.
- Le backend et la base de données sont conteneurisés ; l'ensemble se déploie sur n'importe quel hôte disposant de Docker.
- Le frontend React, compilé par Vite, est servi par Nginx dans un conteneur autonome.

#### 2.2.5 Maintenabilité
- Architecture en couches stricte (controller / service / repository / entity / dto) empêchant le couplage fort.
- Utilisation de Lombok (`@Data`, `@Builder`) pour réduire le code boilerplate des entités.
- DTOs dédiés pour chaque opération, évitant d'exposer directement les entités JPA.
- Documentation automatique de l'API via Swagger/OpenAPI (springdoc-openapi), accessible sur `/swagger-ui.html`.
- Contrôle de version avec Git et dépôt GitHub.

### 2.3 Diagrammes UML

#### 2.3.1 Diagramme de cas d'utilisation

Ce diagramme présente les deux acteurs principaux du système — le **Client** et l'**Administrateur** — ainsi que l'ensemble des fonctionnalités qu'ils peuvent utiliser. Il met en évidence les relations d'inclusion (`<<include>>`) entre la création de demande et ses sous-tâches (photo, dimensions, type de pièce), et l'extension (`<<extend>>`) de la confirmation de livraison depuis le changement de statut.

```plantuml
@startuml cas-utilisation
' [Voir le fichier docs/uml/cas-utilisation.puml pour le source complet]
left to right direction
skinparam actorStyle awesome

actor "Client" as C
actor "Administrateur\n(Support)" as A

rectangle "Tapisserie App" {
  usecase "S'inscrire" as UC_REG
  usecase "Se connecter" as UC_LOGIN
  usecase "Créer une demande" as UC_CREATE_REQ
  usecase "Prendre une photo / uploader image" as UC_PHOTO
  usecase "Saisir les dimensions" as UC_DIM
  usecase "Choisir le type de pièce" as UC_ROOM
  usecase "Partager la position GPS" as UC_GPS
  usecase "Consulter ses demandes" as UC_LIST_REQ
  usecase "Suivre le statut" as UC_STATUS
  usecase "Recevoir/accepter une offre" as UC_OFFER
  usecase "Discuter (chat)" as UC_CHAT_C
  usecase "Obtenir suggestion IA" as UC_AI
  usecase "Gérer les clients" as UC_CLIENTS
  usecase "Voir toutes les demandes" as UC_ALL_REQ
  usecase "Changer le statut" as UC_CHG_STATUS
  usecase "Envoyer une offre" as UC_SEND_OFFER
  usecase "Répondre au chat" as UC_CHAT_A
}

C --> UC_REG
C --> UC_LOGIN
C --> UC_CREATE_REQ
C --> UC_LIST_REQ
C --> UC_STATUS
C --> UC_OFFER
C --> UC_CHAT_C
C --> UC_AI

UC_CREATE_REQ ..> UC_PHOTO : <<include>>
UC_CREATE_REQ ..> UC_DIM   : <<include>>
UC_CREATE_REQ ..> UC_ROOM  : <<include>>
UC_CREATE_REQ ..> UC_GPS   : <<extend>>

A --> UC_LOGIN
A --> UC_CLIENTS
A --> UC_ALL_REQ
A --> UC_CHG_STATUS
A --> UC_SEND_OFFER
A --> UC_CHAT_A
@enduml
```

#### 2.3.2 Diagramme de classes

Ce diagramme modélise les quatre entités persistantes du système et leurs relations. La classe `User` est la racine du modèle : elle peut créer plusieurs `Request`, chacune pouvant recevoir plusieurs `Offer`. La classe `Message` stocke des identifiants `senderId` et `receiverId` (sans clé étrangère JPA explicite) pour permettre une messagerie bidirectionnelle simple.

```plantuml
@startuml diagramme-classes
' [Voir le fichier docs/uml/diagramme-classes.puml pour le source complet]
skinparam classAttributeIconSize 0

enum Role { CLIENT / ADMIN }
enum RequestStatus { PENDING / VALIDATED / IN_DELIVERY / COMPLETED }
enum OfferStatus { SENT / ACCEPTED / REJECTED }

class User {
  -id : Long
  -fullname : String
  -email : String
  -password : String <<BCrypt>>
  -phone : String
  -address : String
  -role : Role
}

class Request {
  -id : Long
  -roomType : String
  -width : Double
  -height : Double
  -length : Double
  -image : String <<URL>>
  -latitude : Double
  -longitude : Double
  -status : RequestStatus
  -createdAt : Instant
}

class Offer {
  -id : Long
  -price : Double
  -description : String
  -deliveryDelay : String
  -status : OfferStatus
  -createdAt : Instant
}

class Message {
  -id : Long
  -senderId : Long
  -receiverId : Long
  -content : String
  -image : String <<URL>>
  -createdAt : Instant
}

User "1" --> "0..*" Request
Request "1" --> "0..*" Offer
User ..> Message
@enduml
```

#### 2.3.3 Diagramme d'activité

Ce diagramme décrit le flux complet du cycle de vie d'une demande, depuis sa soumission par le client jusqu'à la confirmation de livraison par l'administrateur. Il illustre les points de décision clés : l'administrateur peut accepter ou rejeter une demande, et le client peut accepter ou refuser l'offre proposée.

```plantuml
@startuml diagramme-activite
' [Voir le fichier docs/uml/diagramme-activite.puml pour le source complet]
|Client Mobile|
start
:S'authentifier (JWT);
:Prendre une photo + saisir dimensions + choisir type de pièce;
fork
  :Partager la position GPS;
fork again
  :Ignorer la localisation;
end fork
:Soumettre la demande (POST /api/requests) — statut PENDING;

|Administrateur|
:Voir la demande;
if (Acceptable ?) then (oui)
  :Changer statut → VALIDATED;
  :Envoyer offre (POST /api/offers);
  |Client Mobile|
  if (Accepter l'offre ?) then (oui)
    :Accepter (PUT /api/offers/{id}/status ACCEPTED);
    |Administrateur|
    :Livraison → statut IN_DELIVERY;
    :Statut → COMPLETED;
    stop
  else (refuser)
    stop
  endif
else (non)
  :Contacter le client via chat;
  stop
endif
@enduml
```

#### 2.3.4 Diagramme de séquence

Ce diagramme détaille les interactions entre les composants lors du scénario "Le client crée une demande avec photo". Il met en évidence le double appel HTTP nécessaire (upload de l'image puis création de la demande), la présence du token JWT dans chaque requête, et le traitement côté backend (validation JWT par le filtre de sécurité, persistance JPA en base PostgreSQL).

```plantuml
@startuml diagramme-sequence
' [Voir le fichier docs/uml/diagramme-sequence.puml pour le source complet]
actor "Client (Android)" as C
participant "Retrofit" as R
participant "FileController" as FC
participant "FileStorageService" as FS
participant "RequestController" as RC
participant "RequestService" as RS
database "PostgreSQL" as DB

note over C,DB : JWT requis sur chaque requête (Authorization: Bearer <token>)

C -> R : upload(image)
R -> FC : POST /api/files/upload [multipart]
FC -> FS : store(MultipartFile)
FS --> FC : urlPublique
FC --> R : { "url": "http://…/uploads/xyz.jpg" }

C -> R : createRequest(roomType, dimensions, imageUrl, lat, lng)
R -> RC : POST /api/requests [JSON]
RC -> RS : create(userId, req)
RS -> DB : INSERT INTO requests …
DB --> RS : Request
RS --> RC : RequestDto
RC --> R : HTTP 200 RequestDto
R --> C : RequestDto
@enduml
```

#### 2.3.5 Diagramme d'architecture

Ce diagramme représente l'architecture globale du système. Les deux clients (application Android et navigateur web) communiquent exclusivement avec le backend Spring Boot via des requêtes REST/JSON authentifiées par JWT. Le backend s'appuie sur PostgreSQL pour la persistance, sur le système de fichiers local (volume Docker) pour le stockage des images, et appelle optionnellement l'API OpenAI pour les suggestions IA.

```plantuml
@startuml architecture
' [Voir le fichier docs/uml/architecture.puml pour le source complet]
node "Android" { component "App Mobile (Retrofit + JWT)" as MOB }
node "Navigateur" { component "Dashboard React (Axios + JWT)" as WEB }
node "Docker: tapisserie-backend:8080" {
  component "Controllers REST" as CTRL
  component "Services + JPA" as SVC
  component "Spring Security (JWT)" as SEC
  component "Fichiers /app/uploads" as FILES
}
database "Docker: PostgreSQL:5432" as DB
cloud "OpenAI API" as AI

MOB --> CTRL : REST/JSON [Bearer JWT]
WEB --> CTRL : REST/JSON [Bearer JWT]
CTRL --> SEC
CTRL --> SVC
SVC --> DB
SVC --> FILES
SVC --> AI : POST /v1/chat/completions\n(si API key configurée)
@enduml
```

---

## Chapitre 3 — Étude Technique

### 3.1 Technologies utilisées

#### 3.1.1 Application mobile — Android (Java)

| Technologie | Version | Justification |
|-------------|---------|---------------|
| Android Studio | Flamingo + | IDE officiel Google, intégration native du SDK Android |
| Java | 17 | Langage stable et mature pour Android ; maîtrise solide de l'équipe |
| Architecture MVVM | — | Séparation claire View / ViewModel / Model ; cycle de vie géré par `ViewModel` et `LiveData` |
| Retrofit 2 | 2.9+ | Client HTTP de référence pour Android ; gère la sérialisation JSON via Gson |
| RecyclerView | — | Affichage efficace des listes de demandes et messages avec recyclage des vues |
| Material Design 3 | — | Composants UI standards (boutons, cartes, snackbars) conformes aux guidelines Google |
| CameraX / Intent Caméra | — | Capture photo : CameraX pour les appareils modernes, fallback Intent caméra système |
| Google Maps SDK | — | Affichage de la carte avec un marqueur à la position de la demande |
| FusedLocationProvider | — | Obtention de la position GPS de haute précision avec économie de batterie |
| SharedPreferences | — | Stockage persistant du token JWT et des informations basiques de l'utilisateur connecté |

**Justification du choix Java vs Kotlin :** Java reste un choix parfaitement valide pour le développement Android, notamment dans un contexte pédagogique où la maîtrise du langage est déjà acquise. L'architecture MVVM, les bibliothèques AndroidX et Retrofit fonctionnent de manière identique en Java et en Kotlin.

#### 3.1.2 Backend — Spring Boot 3

| Technologie | Version | Justification |
|-------------|---------|---------------|
| Spring Boot | 3.x | Framework applicatif Java de référence ; auto-configuration, gestion des dépendances, serveur Tomcat embarqué |
| Spring Security | 6.x | Gestion de l'authentification et des autorisations ; filtre JWT personnalisé (`JwtAuthFilter`) |
| JWT (jjwt) | 0.12+ | Tokens sans état (stateless), adaptés à une API REST consommée par mobile et web |
| Spring Data JPA / Hibernate | — | ORM permettant de manipuler les entités Java sans écrire de SQL manuel |
| PostgreSQL | 16 | Base de données relationnelle robuste pour la production |
| H2 (en-mémoire) | — | Base embarquée pour les tests et le développement local, sans installation |
| Lombok | — | Réduction du code boilerplate (`@Data`, `@Builder`, `@NoArgsConstructor`, etc.) |
| springdoc-openapi | — | Génération automatique de la documentation Swagger UI depuis les annotations Java |
| BCrypt | — | Algorithme de hachage adaptatif pour les mots de passe, résistant aux attaques par force brute |
| RestTemplate | — | Client HTTP utilisé pour appeler l'API OpenAI (sans dépendance tierce supplémentaire) |

**Justification du choix Spring Boot :** Spring Boot est le framework Java le plus utilisé en entreprise. Son écosystème mature (Security, Data, Web, Actuator) permet de construire une API REST complète en un temps réduit, tout en garantissant la qualité et la sécurité du code.

#### 3.1.3 Dashboard Admin — React

| Technologie | Version | Justification |
|-------------|---------|---------------|
| React.js | 18+ | Bibliothèque UI déclarative, basée sur les composants ; écosystème très riche |
| Vite | 5+ | Bundler ultra-rapide remplaçant Create React App ; HMR instantané en développement |
| Material UI (MUI) | v5 | Bibliothèque de composants React implémentant Material Design ; cohérence visuelle avec le frontend mobile |
| Axios | 1.x | Client HTTP avec intercepteurs pour injecter automatiquement le token JWT dans les requêtes |
| React Router | v6 | Routage côté client avec routes imbriquées et navigation protégée (`ProtectedRoute`) |
| Nginx | stable | Serveur web servant le build React statique dans le conteneur Docker de production |

**Justification du choix React :** React est aujourd'hui la bibliothèque frontend la plus demandée sur le marché du travail. Sa nature basée sur les composants favorise la réutilisabilité du code. Couplé à Material UI, il permet de livrer un dashboard professionnel en peu de temps.

#### 3.1.4 Intelligence Artificielle — OpenAI

Le module IA s'appuie sur l'**API OpenAI Chat Completions** avec le modèle **gpt-4o-mini**, choisi pour son excellent rapport qualité/coût pour des tâches de génération de texte court. Le service `AiService` construit un prompt structuré en français (type de pièce, couleur souhaitée, dimensions), l'envoie à l'API, et extrait la réponse textuelle.

Un **fallback local déterministe** est implémenté dans la même classe : si la clé API n'est pas configurée (variable d'environnement `OPENAI_API_KEY`), le service retourne une suggestion générée localement en fonction de la superficie calculée et du type de pièce. Ce mécanisme garantit que la fonctionnalité reste opérationnelle lors d'une démonstration sans clé API.

Les couleurs recommandées sont également générées localement selon une table de correspondance (ex. : salon → Taupe, Bleu canard, Terracotta ; chambre → Beige, Vert sauge, Bleu pastel).

#### 3.1.5 DevOps — Docker

Docker Compose orchestre trois services :

| Service | Image | Port exposé |
|---------|-------|-------------|
| `db` | `postgres:16-alpine` | 5432 |
| `backend` | Build local (`./backend`) | 8080 |
| `admin` | Build local (`./admin`) + Nginx | 3000 |

Un healthcheck PostgreSQL (`pg_isready`) garantit que le backend ne démarre qu'une fois la base prête. Les fichiers uploadés sont persistés dans un volume nommé `uploads_data`. Le schéma SQL est initialisé automatiquement au premier démarrage via le mécanisme `docker-entrypoint-initdb.d`.

### 3.2 Architecture globale

L'application suit une **architecture 3-tiers** classique :

- **Tier 1 — Présentation :** L'application Android (clients mobiles) et le dashboard React (administrateur) constituent la couche de présentation. Ces deux clients sont totalement indépendants et communiquent exclusivement avec le backend via HTTP.
- **Tier 2 — Logique métier :** Le backend Spring Boot expose une API REST sur le port 8080. Il implémente toute la logique métier et les règles de sécurité.
- **Tier 3 — Données :** PostgreSQL stocke les données persistantes. Le système de fichiers Docker (volume) stocke les images uploadées.

Le backend est également le seul point d'intégration avec les services externes (API OpenAI).

### 3.3 Architecture mobile — MVVM

L'application Android adopte le pattern **MVVM (Model-View-ViewModel)** :

- **Model :** Les classes de données (POJOs) représentant les entités (User, Request, Offer, Message) et les interfaces Retrofit décrivant les appels API.
- **ViewModel :** Hérite de `AndroidViewModel` ; expose des `LiveData` observables par la vue. Contient la logique d'appel aux repositories Retrofit et gère les états de chargement et d'erreur.
- **View :** Les `Activity` et `Fragment` XML observent les `LiveData` du ViewModel. Elles ne contiennent pas de logique métier et se limitent à mettre à jour l'interface.

Cette architecture garantit la séparation des responsabilités et la survie de l'état lors des rotations d'écran.

### 3.4 Architecture backend — Controller / Service / Repository / Entity

```
com.tapisserie
├── controller/          — Gestion des requêtes HTTP, validation, autorisation
│   ├── AuthController   — POST /api/auth/register, /api/auth/login
│   ├── UserController   — GET/PUT /api/users/...
│   ├── FileController   — POST /api/files/upload
│   ├── RequestController— CRUD /api/requests
│   ├── OfferController  — CRUD /api/offers
│   ├── MessageController— CRUD /api/messages
│   └── AiController     — POST /api/ai/suggest
├── service/             — Logique métier
├── repository/          — Interfaces Spring Data JPA
├── model/               — Entités JPA (User, Request, Offer, Message + enums)
├── dto/                 — Objets de transfert (RegisterRequest, RequestDto, etc.)
├── security/            — JWT (JwtService, JwtAuthFilter, AppUserDetails)
├── config/              — CORS, Security, stockage
└── exception/           — Gestionnaires d'exceptions globaux
```

Chaque controller délègue tout traitement à un service. Les services utilisent les repositories (interfaces `JpaRepository`) pour l'accès aux données. Les entités ne sont jamais exposées directement dans les réponses HTTP : des DTOs sont utilisés à cette fin.

### 3.5 Sécurité

#### Authentification JWT
Le `JwtService` génère des tokens signés avec HMAC-SHA256. Chaque token contient les claims : `sub` (email), `uid` (identifiant), `role`, `name`, ainsi que les dates d'émission et d'expiration. La durée de validité est configurable via la propriété `app.jwt.expiration-ms`.

Le `JwtAuthFilter` intercepte chaque requête HTTP, extrait le token du header `Authorization: Bearer <token>`, le valide via `JwtService.isValid()`, charge les détails de l'utilisateur depuis `CustomUserDetailsService`, et positionne l'authentification dans le `SecurityContext`.

#### Autorisation
- Les routes `/api/auth/**` sont publiques.
- Toutes les autres routes requièrent un token valide.
- Les routes d'administration utilisent `@PreAuthorize("hasRole('ADMIN')")` pour restreindre l'accès.
- Le rôle de l'utilisateur est extrait du token JWT et chargé dans le `SecurityContext` sous forme d'autorité `ROLE_ADMIN` ou `ROLE_CLIENT`.

#### BCrypt
Les mots de passe sont hachés avec `BCryptPasswordEncoder` avant persistance. La vérification lors du login utilise `passwordEncoder.matches()`, sans jamais décoder le hash.

#### CORS
La configuration CORS autorise les origines `http://localhost:3000` (dashboard React en dev) et `http://localhost:5173` (Vite dev server), avec les méthodes HTTP appropriées et le header `Authorization`.

### 3.6 Modèle de données

Le modèle de données comprend quatre tables PostgreSQL :

#### Table `users`
| Colonne | Type | Contraintes |
|---------|------|-------------|
| id | BIGSERIAL | PRIMARY KEY |
| fullname | VARCHAR(255) | NOT NULL |
| email | VARCHAR(255) | NOT NULL, UNIQUE |
| password | VARCHAR(255) | NOT NULL (hash BCrypt) |
| phone | VARCHAR(50) | nullable |
| address | VARCHAR(255) | nullable |
| role | VARCHAR(20) | NOT NULL — CLIENT ou ADMIN |

#### Table `requests`
| Colonne | Type | Contraintes |
|---------|------|-------------|
| id | BIGSERIAL | PRIMARY KEY |
| user_id | BIGINT | NOT NULL, FK → users(id) |
| room_type | VARCHAR(50) | NOT NULL (salon/chambre/cuisine/bureau) |
| width | DOUBLE PRECISION | nullable |
| height | DOUBLE PRECISION | nullable |
| length | DOUBLE PRECISION | nullable |
| image | VARCHAR(512) | nullable (URL publique) |
| latitude | DOUBLE PRECISION | nullable |
| longitude | DOUBLE PRECISION | nullable |
| status | VARCHAR(20) | NOT NULL, DEFAULT 'PENDING' |
| created_at | TIMESTAMP | NOT NULL, DEFAULT now() |

#### Table `offers`
| Colonne | Type | Contraintes |
|---------|------|-------------|
| id | BIGSERIAL | PRIMARY KEY |
| request_id | BIGINT | NOT NULL, FK → requests(id) |
| price | DOUBLE PRECISION | NOT NULL |
| description | TEXT | nullable |
| delivery_delay | VARCHAR(100) | nullable |
| status | VARCHAR(20) | NOT NULL, DEFAULT 'SENT' |
| created_at | TIMESTAMP | NOT NULL, DEFAULT now() |

#### Table `messages`
| Colonne | Type | Contraintes |
|---------|------|-------------|
| id | BIGSERIAL | PRIMARY KEY |
| sender_id | BIGINT | NOT NULL |
| receiver_id | BIGINT | NOT NULL |
| content | TEXT | nullable |
| image | VARCHAR(512) | nullable (URL optionnelle) |
| created_at | TIMESTAMP | NOT NULL, DEFAULT now() |

Des index sont définis sur toutes les clés étrangères et les colonnes de filtrage fréquentes pour optimiser les performances des requêtes.

---

## Chapitre 4 — Réalisation

### 4.1 Environnement de travail et outils

| Outil | Usage |
|-------|-------|
| Android Studio (Flamingo+) | Développement de l'application mobile Java |
| IntelliJ IDEA / VS Code | Développement du backend Spring Boot et du frontend React |
| Git + GitHub | Contrôle de version, collaboration, historique du projet |
| Docker Desktop | Construction des images et exécution de Docker Compose |
| Postman / Swagger UI | Test manuel des endpoints REST API |
| pgAdmin / DBeaver | Administration et inspection de la base de données PostgreSQL |
| PlantUML | Génération des diagrammes UML |

### 4.2 Présentation des principales interfaces

#### Application Mobile Android

**Écran de connexion et d'inscription**
*[Capture d'écran : formulaire d'inscription avec champs nom, email, mot de passe, téléphone, adresse]*

*[Capture d'écran : formulaire de connexion avec champs email et mot de passe]*

**Écran principal — Liste des demandes**
*[Capture d'écran : RecyclerView affichant les demandes du client avec statut coloré (chips) et date]*

**Écran de création de demande**
*[Capture d'écran : formulaire étape par étape — sélection type de pièce, saisie dimensions]*

*[Capture d'écran : interface CameraX / galerie pour capturer la photo de la pièce]*

*[Capture d'écran : carte Google Maps avec le marqueur de position GPS]*

**Écran de détail d'une demande**
*[Capture d'écran : photo de la pièce, dimensions, statut actuel, offres reçues]*

**Écran de chat**
*[Capture d'écran : interface de messagerie avec bulles de messages, champ de saisie et bouton d'envoi]*

**Écran de suggestion IA**
*[Capture d'écran : formulaire de saisie (type de pièce, couleur souhaitée) et résultat de suggestion textuelle + palette de couleurs recommandées]*

#### Dashboard Administrateur (React)

**Page de connexion**
*[Capture d'écran : page de login admin avec champs email et mot de passe]*

**Tableau de bord (Dashboard)**
*[Capture d'écran : 4 StatCards — Clients, Demandes totales, En attente, Terminées]*

**Page des clients**
*[Capture d'écran : tableau MUI listant id, nom, email, téléphone, adresse de chaque client]*

**Page des demandes**
*[Capture d'écran : tableau des demandes avec miniature photo, nom client, type de pièce, dimensions, statut Chip, bouton Détails]*

**Page de détail d'une demande**
*[Capture d'écran : photo agrandie, informations client, carte Google Maps embarquée (iframe), sélecteur de statut, formulaire d'envoi d'offre, liste des offres envoyées]*

**Page de messagerie (Chat)**
*[Capture d'écran : liste des conversations à gauche, thread de messages à droite avec bulles bicolores, champ de saisie]*

### 4.3 L'API REST

Le backend expose une API REST sur le chemin de base `/api`. L'authentification utilise le scheme `Bearer` avec un token JWT dans le header `Authorization`.

#### Authentification

| Méthode | Endpoint | Corps | Réponse | Auth |
|---------|----------|-------|---------|------|
| POST | `/api/auth/register` | `{fullname, email, password, phone, address}` | `{token, user}` | Non |
| POST | `/api/auth/login` | `{email, password}` | `{token, user}` | Non |

#### Utilisateurs

| Méthode | Endpoint | Description | Auth |
|---------|----------|-------------|------|
| GET | `/api/users/me` | Profil de l'utilisateur connecté | JWT |
| PUT | `/api/users/me` | Modifier son profil | JWT |
| GET | `/api/users` | Liste de tous les clients (admin) | JWT + ADMIN |
| GET | `/api/users/{id}` | Détail d'un utilisateur (soi-même ou admin) | JWT |

#### Fichiers

| Méthode | Endpoint | Corps | Réponse | Auth |
|---------|----------|-------|---------|------|
| POST | `/api/files/upload` | `multipart/form-data` champ `file` | `{url: string}` | JWT |

#### Demandes

| Méthode | Endpoint | Corps / Paramètre | Réponse | Auth |
|---------|----------|-------------------|---------|------|
| POST | `/api/requests` | `{roomType, width, height, length, image, latitude, longitude}` | `RequestDto` | JWT |
| GET | `/api/requests` | — | `List<RequestDto>` | JWT |
| GET | `/api/requests/{id}` | — | `RequestDto` | JWT |
| PUT | `/api/requests/{id}/status` | `{status: PENDING|VALIDATED|IN_DELIVERY|COMPLETED}` | `RequestDto` | JWT + ADMIN |

#### Offres

| Méthode | Endpoint | Corps / Paramètre | Réponse | Auth |
|---------|----------|-------------------|---------|------|
| POST | `/api/offers` | `{requestId, price, description, deliveryDelay}` | `OfferDto` | JWT + ADMIN |
| GET | `/api/offers?requestId={id}` | Filtre par demande | `List<OfferDto>` | JWT |
| PUT | `/api/offers/{id}/status` | `{status: SENT|ACCEPTED|REJECTED}` | `OfferDto` | JWT |

#### Messages

| Méthode | Endpoint | Corps / Paramètre | Réponse | Auth |
|---------|----------|-------------------|---------|------|
| POST | `/api/messages` | `{receiverId, content, image}` | `MessageDto` | JWT |
| GET | `/api/messages?withUserId={id}` | Conversation avec un utilisateur | `List<MessageDto>` | JWT |
| GET | `/api/messages/conversations` | Liste des conversations (admin) | `List<ConversationDto>` | JWT + ADMIN |

#### Assistant IA

| Méthode | Endpoint | Corps | Réponse | Auth |
|---------|----------|-------|---------|------|
| POST | `/api/ai/suggest` | `{roomType, color, width, height, length}` | `{suggestion: string, colors: string[]}` | JWT |

La documentation interactive complète est disponible via Swagger UI sur `http://localhost:8080/swagger-ui.html`.

### 4.4 Intégration OpenAI

Le `AiService` illustre une intégration propre et défensive d'une API externe :

1. **Construction du prompt :** La méthode `buildPrompt()` construit un message utilisateur en français décrivant le contexte (type de pièce, couleur souhaitée, dimensions en mètres).

2. **Appel API :** Si la propriété `app.openai.api-key` est renseignée, le service envoie une requête POST à `https://api.openai.com/v1/chat/completions` avec :
   - Modèle : `gpt-4o-mini` (configurable via `app.openai.model`)
   - Prompt système : "Tu es un décorateur d'intérieur. Donne un conseil court (2-3 phrases) en français sur le choix de tapisserie."
   - `max_tokens: 160`, `temperature: 0.7`

3. **Extraction de la réponse :** La méthode `extractContent()` navigue dans la structure JSON de la réponse OpenAI pour extraire le champ `choices[0].message.content`.

4. **Fallback local :** Si la clé est absente ou si l'appel échoue (timeout, quota dépassé, réseau), la méthode `localSuggestion()` calcule une suggestion déterministe :
   - Petite superficie (< 12 m²) → couleur claire recommandée
   - Grande superficie → couleur plus contrastée
   - Message formaté mentionnant le type de pièce, la superficie et les caractéristiques recommandées

5. **Couleurs recommandées :** La méthode `suggestColors()` retourne une liste de 3 couleurs selon le type de pièce et la superficie, sans appel API.

### 4.5 Intégration GPS et Google Maps

#### Sur mobile (Android)
La localisation GPS est obtenue via le `FusedLocationProviderClient` de Google Play Services. Ce fournisseur fusionne les données GPS, Wi-Fi et réseau cellulaire pour fournir la position la plus précise possible tout en minimisant la consommation de batterie.

La permission `ACCESS_FINE_LOCATION` est demandée à l'exécution (runtime permission Android 6+). Si l'utilisateur refuse, le champ `latitude`/`longitude` est simplement omis de la demande (champs nullable en base).

La carte est affichée via le **Google Maps SDK for Android**, avec un marqueur positionnant la demande. L'utilisateur peut faire glisser le marqueur pour affiner sa position.

#### Sur le dashboard admin (React)
Le détail de chaque demande affiche la localisation via une `<iframe>` Google Maps embarquée :
```
https://www.google.com/maps?q={latitude},{longitude}&z=15&output=embed
```
Si la demande ne contient pas de coordonnées (`latitude == null`), une alerte informe l'administrateur que la position n'a pas été partagée.

### 4.6 Le système de chat

Le chat est implémenté via un mécanisme de **polling long** simple et efficace :

- **Envoi de message :** `POST /api/messages` avec `{receiverId, content, image}`. L'`image` est une URL obtenue après upload préalable via `/api/files/upload`.
- **Lecture de la conversation :** `GET /api/messages?withUserId={id}` retourne tous les messages entre les deux utilisateurs, triés par date.
- **Conversations administrateur :** `GET /api/messages/conversations` retourne la liste des dernières conversations actives avec le nom du client et le dernier message.
- **Rafraîchissement :** Le dashboard admin actualise la conversation ouverte toutes les **4 secondes** via `setInterval`. Ce mécanisme simple suffit pour une application à faible charge et évite la complexité de WebSocket.
- **Affichage :** Les messages sont représentés par des bulles bicolores (bleu = mes messages, blanc = messages reçus), avec support des images en pièce jointe.

### 4.7 Le dashboard administrateur

Le dashboard est une **Single Page Application (SPA)** React protégée par un `ProtectedRoute` qui redirige vers `/login` si aucun token valide n'est trouvé dans le `localStorage`.

Il comprend 5 pages :

1. **DashboardPage (`/`)** — 4 statistiques en temps réel calculées depuis l'API : nombre de clients, demandes totales, demandes en attente (PENDING), demandes terminées (COMPLETED).

2. **ClientsPage (`/clients`)** — Tableau Material UI listant tous les clients avec leurs informations de contact.

3. **RequestsPage (`/requests`)** — Tableau avec miniature photo (Avatar), informations client, type de pièce, dimensions (L×l×H), statut coloré. Bouton "Détails" pour naviguer vers la page de détail.

4. **RequestDetailPage (`/requests/:id`)** — Page riche permettant de :
   - Visualiser la photo de la pièce
   - Lire les dimensions et le type de pièce
   - Voir les informations du client avec lien direct vers le chat
   - Visualiser la position GPS sur une carte intégrée
   - Changer le statut de la demande
   - Envoyer une proposition commerciale (prix en MAD, délai, description)
   - Consulter la liste des offres déjà envoyées avec leur statut

5. **ChatPage (`/chat`)** — Interface de messagerie deux panneaux : liste des conversations à gauche, thread de messages à droite. Rafraîchissement automatique toutes les 4 secondes. Accessible depuis la page de détail via le bouton "Ouvrir la conversation" (`?userId=`).

### 4.8 Déploiement Docker

L'ensemble de l'infrastructure est décrit dans le fichier `docker-compose.yml` à la racine du projet. Le déploiement complet se fait en une seule commande :

```bash
cp .env.example .env     # puis renseignez APP_JWT_SECRET et APP_ADMIN_PASSWORD
docker compose up --build
```

Cette commande :
1. Construit l'image du backend à partir du `Dockerfile` dans `./backend` (Maven wrapper + JDK 21)
2. Construit l'image du frontend à partir du `Dockerfile` dans `./admin` (Node.js + Vite build + Nginx)
3. Lance le conteneur PostgreSQL 16 et attend qu'il soit prêt (healthcheck `pg_isready`)
4. Lance le backend (dépend de la santé de la base)
5. Lance le dashboard React (dépend du backend)

Les URLs d'accès après démarrage :
- **API + Swagger :** `http://localhost:8080/swagger-ui.html`
- **Dashboard Admin :** `http://localhost:3000` (admin@tapisserie.com / `APP_ADMIN_PASSWORD`)

Les **variables d'environnement** configurables :
- `APP_JWT_SECRET` — clé secrète JWT (obligatoire)
- `APP_ADMIN_PASSWORD` — mot de passe du compte admin (obligatoire)
- `OPENAI_API_KEY` — clé API OpenAI (optionnelle ; fallback local si absente)
- `OPENAI_MODEL` — modèle OpenAI (défaut : `gpt-4o-mini`)

Les **volumes persistants** :
- `db_data` — données PostgreSQL
- `uploads_data` — images uploadées par les clients

### 4.9 Tests

#### Tests de l'API (manuel via Swagger UI / Postman)

| Scénario | Endpoint testé | Résultat attendu |
|----------|---------------|-----------------|
| Inscription client | POST /api/auth/register | HTTP 200, token JWT retourné |
| Connexion valide | POST /api/auth/login | HTTP 200, token JWT + infos utilisateur |
| Connexion invalide | POST /api/auth/login | HTTP 401 |
| Upload image | POST /api/files/upload | HTTP 200, URL publique retournée |
| Création demande | POST /api/requests | HTTP 200, RequestDto avec statut PENDING |
| Liste demandes client | GET /api/requests | HTTP 200, uniquement ses propres demandes |
| Liste demandes admin | GET /api/requests (token admin) | HTTP 200, toutes les demandes |
| Changement statut (admin) | PUT /api/requests/{id}/status | HTTP 200, nouveau statut |
| Changement statut (client) | PUT /api/requests/{id}/status | HTTP 403 Forbidden |
| Envoi offre | POST /api/offers | HTTP 200, OfferDto statut SENT |
| Acceptation offre | PUT /api/offers/{id}/status {ACCEPTED} | HTTP 200, statut ACCEPTED |
| Envoi message | POST /api/messages | HTTP 200, MessageDto |
| Suggestion IA (sans clé) | POST /api/ai/suggest | HTTP 200, suggestion locale |
| Suggestion IA (avec clé) | POST /api/ai/suggest | HTTP 200, suggestion OpenAI |

#### Tests de l'application mobile (smoke test)

| Scénario | Actions | Résultat attendu |
|----------|---------|-----------------|
| Inscription et connexion | Créer un compte, se connecter | Token stocké, accès à la page principale |
| Création demande complète | Photo + dimensions + GPS + type | Demande créée, visible dans la liste |
| Suivi de statut | Admin change statut → VALIDATED | Statut mis à jour côté client |
| Réception offre | Admin envoie offre | Offre visible dans le détail de la demande |
| Acceptation offre | Client accepte l'offre | Statut offre → ACCEPTED |
| Chat | Client envoie message, admin répond | Messages visibles des deux côtés |
| Suggestion IA | Saisie type + dimensions | Suggestion texte + couleurs affichées |

---

## Conclusion

### Résultats obtenus

Au terme de ce projet, nous avons réalisé un système fonctionnel de bout en bout répondant à l'ensemble des objectifs fixés :

- Une **application mobile Android** complète, couvrant l'inscription, l'authentification, la soumission de demandes avec photo et GPS, le suivi de statut, le chat et les suggestions IA.
- Un **backend Spring Boot 3** robuste exposant 20+ endpoints REST documentés, sécurisés par JWT et testés manuellement.
- Un **dashboard React** permettant à l'administrateur de gérer l'ensemble du cycle de vie des demandes, de communiquer avec les clients et de visualiser les statistiques.
- Une **intégration OpenAI** légère avec fallback local garantissant la disponibilité de la fonctionnalité en toutes circonstances.
- Un **déploiement Docker Compose** one-command, reproductible sur n'importe quel environnement.

Ce projet a permis de maîtriser une stack technologique industrielle complète, couvrant le développement mobile, le développement web backend et frontend, la sécurité applicative, l'intégration d'une API IA externe et le déploiement conteneurisé.

### Difficultés rencontrées

- **Configuration CORS :** La communication entre les différents clients (mobile sur un émulateur, dashboard sur localhost:3000, backend sur localhost:8080) a nécessité une configuration CORS précise pour autoriser les bonnes origines sans compromettre la sécurité.
- **Gestion des permissions Android :** Les permissions caméra et localisation nécessitent une gestion runtime complexe avec des callbacks et des cas de refus utilisateur à traiter gracieusement.
- **Synchronisation du chat :** L'absence de WebSocket implique un mécanisme de polling qui, bien que fonctionnel, n'est pas idéal pour la consommation réseau. La fréquence de 4 secondes est un compromis acceptable.
- **Intégration OpenAI :** Le parsing de la réponse JSON de l'API OpenAI (structure imbriquée `choices[0].message.content`) et la gestion robuste des erreurs (timeout, quota, clé invalide) ont demandé une attention particulière.
- **Docker Compose multi-service :** La dépendance conditionnelle (backend attend que PostgreSQL soit healthy) et la configuration des URLs inter-conteneurs ont nécessité plusieurs ajustements.

### Améliorations futures

1. **Notifications push :** Intégration de Firebase Cloud Messaging (FCM) pour notifier le client en temps réel lors d'un changement de statut ou d'un nouveau message, remplaçant ainsi le polling.
2. **Paiement en ligne :** Intégration d'une passerelle de paiement (Stripe, PayPal ou solution locale CMI) pour permettre le règlement directement depuis l'application.
3. **Vision par ordinateur :** Utilisation de l'API OpenAI Vision (gpt-4o) ou d'un modèle spécialisé pour analyser automatiquement la photo de la pièce et estimer les dimensions ou suggérer des designs.
4. **Application iOS :** Développement d'une version iOS en Swift / SwiftUI ou migration vers Flutter pour une base de code cross-platform unique.
5. **Tableau de bord analytique :** Ajout de graphiques (recharts ou Chart.js) dans le dashboard pour visualiser l'évolution des commandes dans le temps, le chiffre d'affaires et les délais moyens.
6. **WebSocket / Server-Sent Events :** Remplacement du polling du chat par une connexion persistante pour une messagerie en temps réel véritable.
7. **Tests automatisés :** Mise en place de tests unitaires (JUnit 5 + Mockito) et d'intégration (Spring Boot Test + Testcontainers) pour le backend, et de tests de composants React (Jest + Testing Library).
8. **CI/CD :** Pipeline GitHub Actions pour construire, tester et déployer automatiquement les conteneurs sur un serveur cloud (VPS, AWS, Azure).

---

## Bibliographie / Webographie

### Frameworks et bibliothèques

- **Spring Boot** — Documentation officielle : https://docs.spring.io/spring-boot/docs/current/reference/html/
- **Spring Security** — Guide JWT : https://spring.io/guides/topicals/spring-security-architecture
- **Spring Data JPA** — https://docs.spring.io/spring-data/jpa/docs/current/reference/html/
- **springdoc-openapi** — https://springdoc.org/
- **React.js** — Documentation officielle : https://react.dev/
- **Material UI** — https://mui.com/material-ui/getting-started/
- **React Router v6** — https://reactrouter.com/en/main
- **Axios** — https://axios-http.com/docs/intro
- **Vite** — https://vitejs.dev/guide/
- **Retrofit** — https://square.github.io/retrofit/
- **Google Maps SDK for Android** — https://developers.google.com/maps/documentation/android-sdk/
- **FusedLocationProvider** — https://developers.google.com/location-context/fused-location-provider
- **CameraX** — https://developer.android.com/training/camerax

### Base de données et infrastructure

- **PostgreSQL 16** — Documentation : https://www.postgresql.org/docs/16/
- **Docker** — https://docs.docker.com/
- **Docker Compose** — https://docs.docker.com/compose/
- **Hibernate ORM** — https://hibernate.org/orm/documentation/

### Intelligence artificielle

- **OpenAI API — Chat Completions** — https://platform.openai.com/docs/api-reference/chat
- **Modèle gpt-4o-mini** — https://platform.openai.com/docs/models

### Sécurité

- **JWT (RFC 7519)** — https://datatracker.ietf.org/doc/html/rfc7519
- **jjwt library** — https://github.com/jwtk/jjwt
- **BCrypt** — https://en.wikipedia.org/wiki/Bcrypt

### Méthodologie et architecture

- **MVVM sur Android** — https://developer.android.com/topic/architecture
- **Architecture REST** — Roy Fielding, *Architectural Styles and the Design of Network-based Software Architectures*, 2000
- **Martin Fowler** — *Patterns of Enterprise Application Architecture*, Addison-Wesley, 2002
