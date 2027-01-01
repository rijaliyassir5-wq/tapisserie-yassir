# Tapisserie App — Backend (Spring Boot)

API REST sécurisée par JWT qui alimente l'application mobile Android et le
dashboard admin React.

## Stack
Spring Boot 3.2 · Spring Security (JWT) · Spring Data JPA/Hibernate ·
PostgreSQL (prod/docker) · H2 (dev local) · springdoc-openapi (Swagger) ·
upload de fichiers · intégration OpenAI.

## Démarrer

### Option A — Docker (recommandé, rien à installer)
Depuis la racine du projet :
```bash
cp .env.example .env     # puis renseignez APP_JWT_SECRET et APP_ADMIN_PASSWORD
docker compose up --build
```
Le backend démarre sur http://localhost:8080 avec PostgreSQL.

### Option B — Local avec H2 (aucune base à installer)
Nécessite **JDK 17** et **Maven** :
```bash
cd backend
mvn spring-boot:run
```
Le profil par défaut utilise une base **H2 en mémoire** : aucune configuration
de base de données n'est requise.

## URLs utiles
| Ressource            | URL                                            |
|----------------------|------------------------------------------------|
| Base API             | http://localhost:8080/api                      |
| Swagger UI           | http://localhost:8080/swagger-ui.html          |
| OpenAPI JSON         | http://localhost:8080/v3/api-docs              |
| Console H2 (dev)     | http://localhost:8080/h2-console               |
| Fichiers uploadés    | http://localhost:8080/uploads/<fichier>        |

## Comptes créés automatiquement
Avec Docker, seul le compte admin est créé, avec le mot de passe
`APP_ADMIN_PASSWORD`. Modifier cette valeur puis redémarrer met le compte à jour.
Le backend refuse de démarrer si `APP_JWT_SECRET` ou `APP_ADMIN_PASSWORD` manque.

En développement local (profil `local`, par défaut) :

| Rôle   | Email                  | Mot de passe |
|--------|------------------------|--------------|
| Admin  | admin@tapisserie.com   | admin123     |
| Client | client@tapisserie.com  | client123    |

## Activer OpenAI (optionnel)
Sans clé, une suggestion **locale** de repli est renvoyée (l'app reste
fonctionnelle). Pour utiliser l'API OpenAI, exportez la variable avant de
lancer :
```bash
export OPENAI_API_KEY=sk-...
# ou avec docker compose : OPENAI_API_KEY=sk-... docker compose up
```

## Principaux endpoints
| Méthode | Chemin                       | Rôle    | Description                          |
|---------|------------------------------|---------|--------------------------------------|
| POST    | /api/auth/register           | public  | Inscription                          |
| POST    | /api/auth/login              | public  | Connexion → JWT                      |
| GET/PUT | /api/users/me                | auth    | Profil courant                       |
| GET     | /api/users                   | admin   | Liste des clients                    |
| GET     | /api/users/support           | auth    | Contact support (pour le chat)       |
| POST    | /api/files/upload            | auth    | Upload image (JPEG, PNG, GIF, WebP, HEIC) → URL |
| POST    | /api/requests                | client  | Créer une demande                    |
| GET     | /api/requests                | auth    | Demandes (les siennes / toutes)      |
| GET     | /api/requests/{id}           | propriétaire / admin | Détail d'une demande    |
| PUT     | /api/requests/{id}/status    | admin   | Changer le statut                    |
| POST    | /api/offers                  | admin   | Envoyer une offre                    |
| GET     | /api/offers?requestId=       | propriétaire / admin | Offres d'une demande    |
| PUT     | /api/offers/{id}/status      | propriétaire / admin | Accepter / refuser une offre |
| POST    | /api/messages                | auth    | Envoyer un message                   |
| GET     | /api/messages?withUserId=    | auth    | Conversation                         |
| GET     | /api/messages/conversations  | admin   | Liste des conversations              |
| POST    | /api/ai/suggest              | auth    | Suggestion déco (OpenAI)             |

## Architecture
```
controller/  → expose les endpoints REST
service/     → logique métier
repository/  → accès aux données (Spring Data JPA)
model/       → entités (User, Request, Message, Offer) + enums
dto/         → objets de transfert (records)
security/    → JWT (JwtService, JwtAuthFilter, AppUserDetails)
config/      → Security, CORS, Swagger, seed des données, fichiers statiques
```

## Tests
```bash
mvn test   # contrôle d'accès entre clients, configuration de déploiement, démarrage
```
