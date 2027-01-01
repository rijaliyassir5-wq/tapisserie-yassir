# 🧵 Tapisserie App — Projet de Fin d'Études (PFA)

Application complète permettant à un client de **photographier une pièce**, de
saisir ses **dimensions**, de partager sa **position GPS**, de **discuter** avec
le support, de recevoir des **propositions de tapisseries** et de **suivre sa
commande**. Un **administrateur** gère l'ensemble depuis un dashboard web.

Le projet est volontairement **minimaliste mais entièrement fonctionnel**, et
couvre toutes les exigences académiques : application mobile, backend REST,
dashboard web, base de données, chat, GPS/Maps, IA (OpenAI), UML, rapport,
présentation et DevOps.

---

## 🏗️ Architecture

```
┌─────────────────┐        ┌─────────────────┐
│  App Mobile     │        │ Dashboard Admin │
│ Android / Java  │        │ React + MUI     │
│ (Retrofit/MVVM) │        │ (Axios)         │
└────────┬────────┘        └────────┬────────┘
         │  HTTP/JSON + JWT          │
         └────────────┬──────────────┘
                      ▼
          ┌────────────────────────┐        ┌──────────────┐
          │   Backend Spring Boot  │ ─────▶ │  OpenAI API  │
          │   REST API (JWT)       │        └──────────────┘
          └───────────┬────────────┘
                      ▼
          ┌────────────────────────┐
          │  PostgreSQL  +  /uploads│
          └────────────────────────┘
```

## 📁 Composants du dépôt

| Dossier      | Description                                   | Stack |
|--------------|-----------------------------------------------|-------|
| [`backend/`](backend/)   | API REST sécurisée JWT, upload, OpenAI, Swagger | Spring Boot 3, JPA, PostgreSQL/H2 |
| [`admin/`](admin/)       | Dashboard d'administration web                  | React, Vite, Material UI, Axios |
| [`mobile/`](mobile/)     | Application cliente Android                     | Java, MVVM, Retrofit, Maps, CameraX |
| [`database/`](database/) | Schéma SQL de la base                           | PostgreSQL |
| [`docs/`](docs/)         | UML, rapport PFA, présentation                  | PlantUML, Markdown/Marp |
| [`docker-compose.yml`](docker-compose.yml) | Orchestration (db + backend + admin) | Docker |

## 🚀 Démarrage rapide (Docker — tout-en-un)

Prérequis : **Docker** + **Docker Compose**.

```bash
cp .env.example .env     # puis renseignez APP_JWT_SECRET et APP_ADMIN_PASSWORD
docker compose up --build
```

| Service        | URL                                       | Identifiants                |
|----------------|-------------------------------------------|-----------------------------|
| Dashboard admin| http://localhost:3000                     | admin@tapisserie.com / votre `APP_ADMIN_PASSWORD` |
| API + Swagger  | http://localhost:8080/swagger-ui.html     | —                           |
| Base PostgreSQL| localhost:5432                            | tapisserie / tapisserie     |

Ensuite, lancez l'**application mobile** depuis Android Studio (voir
[`mobile/README.md`](mobile/README.md)).

## 🧩 Démarrage sans Docker (dev)

```bash
# 1) Backend (base H2 en mémoire, rien à installer d'autre que JDK 17 + Maven)
cd backend && mvn spring-boot:run

# 2) Dashboard admin
cd admin && npm install && npm run dev      # http://localhost:3000

# 3) Mobile : ouvrir le dossier mobile/ dans Android Studio et Run ▶
```

## 👤 Comptes de démonstration
Créés uniquement en développement local (sans Docker). Avec Docker, seul le
compte admin existe, avec votre `APP_ADMIN_PASSWORD` ; les clients s'inscrivent
depuis l'application mobile.

| Rôle   | Email                  | Mot de passe | Utilisé pour       |
|--------|------------------------|--------------|--------------------|
| Admin  | admin@tapisserie.com   | admin123     | Dashboard web      |
| Client | client@tapisserie.com  | client123    | Application mobile |

## ✨ Fonctionnalités clés à présenter
- Authentification JWT (register / login / logout)
- Upload d'image (caméra + galerie)
- GPS + affichage Google Maps
- Chat client ↔ support (quasi temps réel)
- Dashboard admin : clients, demandes, statuts, offres
- Suggestions de décoration via **OpenAI** (avec repli local)
- Déploiement **Docker Compose**
- Diagrammes **UML**, **rapport** et **présentation** complets

## 🤖 Intégration IA (OpenAI)
Le backend envoie un prompt court à l'API OpenAI et renvoie une suggestion
texte + couleurs compatibles. **Sans clé** `OPENAI_API_KEY`, une suggestion
locale de repli est utilisée — la fonctionnalité reste donc démontrable sans
configuration. Voir [`backend/README.md`](backend/README.md).

## 📚 Documentation
- [`docs/RAPPORT.md`](docs/RAPPORT.md) — rapport PFA (4 chapitres)
- [`docs/PRESENTATION.md`](docs/PRESENTATION.md) — slides (Marp)
- [`docs/uml/`](docs/uml/) — diagrammes UML (cas d'utilisation, classes, séquence, activité, architecture)

## 🛠️ Stack technique
**Mobile** : Android Studio, Java, XML, MVVM, Retrofit, RecyclerView, Material
Design, CameraX/intent, Google Maps SDK, FusedLocationProvider, SharedPreferences ·
**Backend** : Spring Boot, Spring Security (JWT), JPA/Hibernate, PostgreSQL/H2,
upload de fichiers, springdoc/Swagger · **Admin** : React, Vite, Material UI,
Axios, React Router · **DevOps** : Docker, Docker Compose · **IA** : OpenAI API.
