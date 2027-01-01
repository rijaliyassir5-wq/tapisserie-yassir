# Tapisserie App — Dashboard Admin (React)

Interface web d'administration construite avec **React + Vite**, **Material UI**
et **Axios**.

## Fonctionnalités
- Connexion administrateur (JWT)
- Tableau de bord avec statistiques (clients, demandes, en attente, terminées)
- **Clients** : liste avec coordonnées
- **Demandes** : tableau (photo, dimensions, statut) + page de détail :
  - photo de la pièce, dimensions, **localisation Google Maps** (iframe)
  - changement de **statut** de la commande
  - envoi de **propositions** (prix, délai, description) + historique des offres
- **Messagerie** : liste des conversations + fil de discussion en temps quasi réel

## Prérequis
- **Node.js 18+** et npm

## Démarrer en développement
```bash
cd admin
npm install
npm run dev
```
Ouvre http://localhost:3000 (le backend doit tourner sur http://localhost:8080).

Pour pointer vers une autre URL backend, créez un fichier `.env` :
```
VITE_API_URL=http://localhost:8080
```

## Build de production
```bash
npm run build      # génère le dossier dist/
npm run preview    # prévisualise le build
```

## Connexion
En développement local (avec Docker, utilisez votre `APP_ADMIN_PASSWORD`) :

| Email                 | Mot de passe |
|-----------------------|--------------|
| admin@tapisserie.com  | admin123     |

> Seuls les comptes **ADMIN** peuvent se connecter au dashboard.

## Structure
```
src/
├── api/client.js        # instance Axios + interceptors JWT
├── auth/AuthContext.jsx # contexte d'authentification
├── components/Layout.jsx# barre latérale + topbar
├── pages/               # Login, Dashboard, Clients, Requests, RequestDetail, Chat
└── utils/status.js      # libellés/couleurs des statuts
```
