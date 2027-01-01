---
marp: true
theme: default
paginate: true
backgroundColor: #ffffff
color: #1a1a1a
style: |
  section {
    font-family: 'Segoe UI', Arial, sans-serif;
    font-size: 22px;
  }
  h1 { color: #5d4037; border-bottom: 3px solid #8d6e63; padding-bottom: 8px; }
  h2 { color: #4e342e; }
  strong { color: #5d4037; }
  table { font-size: 18px; }
  code { background: #f3e5f5; padding: 2px 6px; border-radius: 4px; }
---

<!--
  TAPISSERIE APP — Présentation Marp
  ===================================
  Cette présentation utilise le format Marp Markdown.
  Pour l'exporter :
    - VS Code : installer l'extension "Marp for VS Code", puis clic droit > "Export Slide Deck"
    - CLI : npm install -g @marp-team/marp-cli
             marp PRESENTATION.md --pptx   (PowerPoint)
             marp PRESENTATION.md --pdf    (PDF)
             marp PRESENTATION.md          (HTML)
-->

# Tapisserie App
## Système de gestion de commandes de tapisserie avec assistant IA

**Projet de Fin d'Études — 2025/2026**

*(Présenté par : Nom de l'étudiant)*
*(Encadrant : Nom de l'encadrant)*
*(Établissement)*

---

## Plan de la présentation

1. Contexte & Problématique
2. Objectifs du projet
3. Solution proposée
4. Architecture globale
5. Technologies utilisées
6. Modèle de données
7. Fonctionnalités — Application mobile
8. Dashboard administrateur
9. Le système de chat
10. Intégration GPS et Google Maps
11. Intégration OpenAI (IA)
12. Déploiement Docker
13. Scénario de démonstration
14. Conclusion & Perspectives
15. Questions

---

## Contexte & Problématique

### Secteur : tapisserie d'intérieur

**Processus actuel (manuel et fragmenté) :**
- Appels téléphoniques pour décrire la pièce
- Déplacements physiques pour mesurer
- Échanges de photos par WhatsApp
- Devis rédigés à la main, sans traçabilité

### Problèmes identifiés

- **Aucune traçabilité** des demandes et échanges
- **Risques d'erreurs** sur les dimensions
- **Délais longs** de réponse et de suivi
- **Pas de visibilité** du client sur l'avancement
- **Charge administrative** manuelle et dispersée

---

## Objectifs du projet

### Objectif principal
Concevoir et réaliser un **système numérique complet** de gestion de commandes de tapisserie, de la demande initiale jusqu'à la livraison.

### Objectifs spécifiques

- **Mobile** : permettre au client de soumettre une demande complète depuis son smartphone
- **Backend** : centraliser la logique métier dans une API REST sécurisée
- **Admin** : offrir un tableau de bord web pour gérer toutes les opérations
- **IA** : enrichir l'expérience avec des suggestions de décoration personnalisées
- **DevOps** : déployer l'ensemble en un conteneur Docker reproductible

---

## Solution proposée

### Architecture 3 composants

```
┌─────────────────┐    REST/JWT    ┌──────────────────────┐
│  App Android    │ ─────────────► │   Backend Spring Boot │
│  (Client)       │                │   (API REST + JWT)    │
└─────────────────┘                └──────────┬───────────┘
                                              │
┌─────────────────┐    REST/JWT              │
│  Dashboard React│ ─────────────►            │
│  (Administrateur│                ┌──────────┴───────────┐
└─────────────────┘                │  PostgreSQL           │
                                   └──────────────────────┘
```

### Le parcours client en 5 étapes
1. S'inscrire / se connecter
2. Photographier sa pièce + saisir dimensions
3. Partager sa position GPS (optionnel)
4. Recevoir et accepter une offre de l'admin
5. Suivre la livraison jusqu'à la confirmation

---

## Architecture globale

### Vue composants (Docker Compose)

| Conteneur | Technologie | Port |
|-----------|-------------|------|
| `tapisserie-db` | PostgreSQL 16 Alpine | 5432 |
| `tapisserie-backend` | Spring Boot 3 + Tomcat | 8080 |
| `tapisserie-admin` | React + Vite + Nginx | 3000 |

### Flux de communication
- Les deux clients (mobile + navigateur) appellent **uniquement** le backend
- Chaque requête porte un **token JWT** dans le header `Authorization`
- Le backend appelle **OpenAI** pour les suggestions IA (avec fallback local)
- Les images uploadées sont stockées dans un **volume Docker persistant**

---

## Technologies utilisées

### Application Mobile
- **Java** — Android Studio, MVVM (ViewModel + LiveData)
- **Retrofit** — client HTTP REST
- **CameraX** — capture photo
- **Google Maps SDK + FusedLocationProvider** — GPS et cartographie
- **Material Design** — RecyclerView, XML layouts

### Backend
- **Spring Boot 3** — API REST, Spring Security (JWT), JPA/Hibernate
- **PostgreSQL** (production) / **H2** (dev local)
- **Swagger/OpenAPI** — documentation automatique (`/swagger-ui.html`)

### Dashboard Admin
- **React 18 + Vite** — SPA moderne
- **Material UI v5** — composants visuels professionnels
- **Axios** — client HTTP avec intercepteurs JWT

### DevOps & IA
- **Docker + Docker Compose** — `docker compose up --build`
- **OpenAI gpt-4o-mini** — suggestions de décoration

---

## Modèle de données

### 4 tables PostgreSQL

```
users          requests           offers           messages
─────────      ────────────       ──────────       ─────────
id             id                 id               id
fullname       user_id ──►users   request_id ──►   sender_id
email          room_type          price            receiver_id
password*      width              description      content
phone          height             delivery_delay   image
address        length             status           created_at
role**         image (URL)        [SENT|ACCEPTED|
               latitude           REJECTED]
               longitude          created_at
               status***
               created_at
```

\* Hash BCrypt — jamais exposé dans l'API
\*\* `CLIENT` ou `ADMIN`
\*\*\* `PENDING` → `VALIDATED` → `IN_DELIVERY` → `COMPLETED`

---

## Fonctionnalités — Application mobile

### Authentification
- Inscription : nom, email, mot de passe, téléphone, adresse
- Connexion : email + mot de passe → **JWT stocké en SharedPreferences**

### Création d'une demande
1. Sélection du type de pièce (salon / chambre / cuisine / bureau)
2. Saisie des dimensions (largeur, longueur, hauteur en mètres)
3. Capture photo via **CameraX** ou galerie → upload → URL
4. Partage de la position **GPS** (FusedLocationProvider) — optionnel

### Suivi et offres
- Liste des demandes avec statut coloré
- Détail : photo, dimensions, offres reçues
- Acceptation / refus d'une offre en un tap

*[Captures d'écran : écrans inscription, création demande, liste demandes]*

---

## Dashboard administrateur

### 5 pages React + Material UI

**Tableau de bord** — 4 statistiques en temps réel
- Nombre de clients | Demandes totales | En attente | Terminées

**Clients** — tableau complet (nom, email, téléphone, adresse)

**Demandes** — tableau avec miniature photo, statut Chip coloré

**Détail d'une demande** — page riche :
- Photo de la pièce, dimensions, infos client
- Carte Google Maps (iframe) pour la position GPS
- Sélecteur de statut (PENDING → VALIDATED → IN_DELIVERY → COMPLETED)
- Formulaire d'offre : prix (MAD), délai, description
- Liste des offres envoyées avec leur statut

**Chat** — messagerie complète

*[Captures d'écran : dashboard, page demandes, détail demande]*

---

## Le système de chat

### Architecture simple et efficace

- **Envoi :** `POST /api/messages` `{receiverId, content, image}`
- **Lecture :** `GET /api/messages?withUserId={id}`
- **Conversations admin :** `GET /api/messages/conversations`

### Interface React — deux panneaux
- **Gauche :** liste des conversations avec nom client et dernier message
- **Droite :** thread de messages avec bulles bicolores
  - Bleu = messages envoyés par l'admin
  - Blanc = messages du client
- Prise en charge des **images jointes**
- Rafraîchissement automatique toutes les **4 secondes**

### Navigation intelligente
Depuis la page de détail d'une demande → bouton **"Ouvrir la conversation"** → pré-sélection automatique du client dans le chat (`?userId=`)

---

## Intégration GPS et Google Maps

### Côté mobile (Android)
- **`FusedLocationProviderClient`** — meilleure précision, économie de batterie
- Permission `ACCESS_FINE_LOCATION` demandée à l'exécution
- Si refus de la permission → `latitude`/`longitude` omis (nullable)
- Marqueur déplaçable sur la carte pour affiner la position

### Côté admin (React)
```html
<iframe
  src="https://www.google.com/maps?q={lat},{lng}&z=15&output=embed"
  width="100%" height="220"
/>
```
- Affichage immédiat sans clé API Google Maps
- Si aucune position → alerte "Position non partagée"

### Données persistées
```sql
latitude  DOUBLE PRECISION  -- ex. 33.5731
longitude DOUBLE PRECISION  -- ex. -7.5898
```

---

## Intégration OpenAI (IA)

### Endpoint : `POST /api/ai/suggest`
```json
Requête : { "roomType": "salon", "color": "beige",
            "width": 5.0, "height": 2.5, "length": 4.0 }

Réponse : {
  "suggestion": "Pour un salon de 20 m², une tapisserie en tons taupe...",
  "colors": ["Taupe", "Bleu canard", "Terracotta"]
}
```

### Logique du AiService

1. Construction d'un **prompt en français** (type pièce + couleur + dimensions)
2. Si `OPENAI_API_KEY` configurée → appel **gpt-4o-mini** (max 160 tokens)
3. En cas d'échec ou clé absente → **fallback local déterministe**
   - Superficie < 12 m² → "couleur claire (beige ou gris clair)"
   - Sinon → couleur selon le type de pièce
4. Couleurs : table de correspondance par type de pièce

### Modèle choisi : `gpt-4o-mini`
Rapport qualité/coût optimal pour de la génération de texte court en français

---

## Déploiement Docker

### Une seule commande

```bash
docker compose up --build
```

### Ce que fait Docker Compose

```yaml
services:
  db:       # PostgreSQL 16-alpine  → port 5432
  backend:  # Spring Boot build     → port 8080
  admin:    # React+Vite+Nginx build → port 3000
```

- Healthcheck PostgreSQL (`pg_isready`) avant démarrage du backend
- Schéma SQL monté dans `docker-entrypoint-initdb.d/`
- Images persistées dans le volume `uploads_data`
- Variable `OPENAI_API_KEY` optionnelle

### URLs après démarrage
- **Swagger UI :** http://localhost:8080/swagger-ui.html
- **Dashboard :** http://localhost:3000 *(admin@tapisserie.com / APP_ADMIN_PASSWORD)*

---

## Scénario de démonstration

### Parcours complet (5 minutes)

| Étape | Acteur | Action |
|-------|--------|--------|
| 1 | Client | S'inscrire sur l'app mobile |
| 2 | Client | Créer une demande : photo d'un salon, 5×4 m, partager GPS |
| 3 | Admin | Voir la demande (PENDING) → changer statut → VALIDATED |
| 4 | Admin | Envoyer une offre : 2 500 MAD, délai 7 jours |
| 5 | Client | Consulter l'offre → Accepter |
| 6 | Admin | Statut → IN_DELIVERY |
| 7 | Client & Admin | Échanger via le chat |
| 8 | Admin | Statut → COMPLETED |
| 9 | Client | Obtenir une suggestion IA pour ce même salon |

---

## Conclusion & Perspectives

### Ce qui a été réalisé

- Application mobile Android complète (Java, MVVM)
- API REST Spring Boot 3 avec JWT, 20+ endpoints documentés
- Dashboard React + Material UI avec 5 pages fonctionnelles
- Chat bidirectionnel, GPS, suggestions IA avec fallback
- Déploiement Docker Compose one-command

### Difficultés surmontées

- Configuration CORS multi-client (mobile + navigateur)
- Permissions Android runtime (caméra, localisation)
- Parsing robuste de l'API OpenAI avec gestion des échecs

### Améliorations futures

- **Notifications push** (Firebase Cloud Messaging)
- **Paiement en ligne** (Stripe / CMI)
- **Vision par ordinateur** — analyse automatique de la photo
- **Application iOS** (Flutter cross-platform)
- **Tests automatisés** (JUnit 5, Testcontainers, React Testing Library)
- **CI/CD** (GitHub Actions + déploiement cloud)

---

# Merci pour votre attention

## Questions ?

---

*Tapisserie App — Projet de Fin d'Études 2025/2026*

**Liens utiles :**
- Swagger UI : `http://localhost:8080/swagger-ui.html`
- Dashboard : `http://localhost:3000`
- Code source : GitHub

**Stack :** Android (Java) · Spring Boot 3 · React · PostgreSQL · Docker · OpenAI
