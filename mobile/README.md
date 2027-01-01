# Tapisserie App — Application Mobile (Android / Java)

Application cliente Android écrite en **Java**, suivant une architecture **MVVM**
(Activities/Fragments → ViewModels → Repositories → API Retrofit).

## Fonctionnalités
- Inscription / connexion / déconnexion (JWT stocké dans SharedPreferences)
- Création d'une demande : photo (caméra **ou** galerie), dimensions, type de pièce
- Partage de la position **GPS** (FusedLocationProvider)
- Suggestion de décoration **IA** (OpenAI via le backend)
- Liste des demandes + suivi du **statut**
- Détail d'une demande avec **Google Maps** (marqueur sur la position)
- Réception et **acceptation / refus** des offres
- **Chat** avec le support (rafraîchissement automatique toutes les 4 s)
- Édition du profil

## Prérequis
- **Android Studio** (Koala 2024.1+ recommandé)
- JDK 17 (fourni avec Android Studio)
- Un émulateur ou un appareil Android (API 24+)

## Configuration

### 1. URL du backend
Par défaut l'app pointe vers `http://10.0.2.2:8080/` (= `localhost` de la machine
hôte, vu depuis l'émulateur). Pour un appareil physique, ajoutez dans
`gradle.properties` l'adresse IP locale de votre PC :
```properties
BASE_URL=http://192.168.1.10:8080/
```

### 2. Clé Google Maps
Pour afficher la carte, créez une clé "Maps SDK for Android" dans la
Google Cloud Console, puis ajoutez-la dans `gradle.properties` :
```properties
MAPS_API_KEY=VOTRE_CLE_ICI
```
> Sans clé, l'application fonctionne entièrement ; seule la carte du détail
> reste grise.

## Lancer le projet
1. **Démarrez d'abord le backend** (voir `../backend/README.md` ou `docker compose up`).
2. Ouvrez le dossier `mobile/` dans **Android Studio** :
   *File → Open → sélectionner `mobile`*.
3. Android Studio synchronise Gradle et **génère automatiquement le wrapper Gradle**.
   (Si vous compilez en ligne de commande sans wrapper, exécutez d'abord
   `gradle wrapper --gradle-version 8.7` une fois.)
4. Cliquez sur **Run ▶**.

## Comptes de démonstration
Disponible avec le backend lancé en local. Avec Docker, créez un compte depuis
l'écran d'inscription.

| Rôle   | Email                   | Mot de passe |
|--------|-------------------------|--------------|
| Client | client@tapisserie.com   | client123    |

(Le compte admin sert au dashboard web, pas à l'app mobile.)

## Arborescence
```
app/src/main/java/com/tapisserie/app/
├── data/
│   ├── model/            # POJOs (User, RequestModel, OfferModel, MessageModel…)
│   ├── remote/           # ApiService (Retrofit) + ApiClient
│   ├── repository/       # Auth, Request, Offer, Chat, Profile, Ai
│   └── SessionManager    # SharedPreferences (token + user)
├── ui/
│   ├── auth/             # Splash, Login, Register + AuthViewModel
│   ├── main/             # MainActivity (BottomNavigation)
│   ├── request/          # Requests / NewRequest / Detail + ViewModels + adapters
│   ├── chat/             # ChatFragment + MessageAdapter + ChatViewModel
│   └── profile/          # ProfileFragment + ProfileViewModel
└── util/                 # Resource, ApiUtil, FileUtil, StatusUtil
```
