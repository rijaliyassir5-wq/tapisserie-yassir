# Documentation — Tapisserie App

Ce dossier contient l'ensemble de la documentation académique du projet de fin d'études **Tapisserie App**.

---

## Structure du dossier

```
docs/
├── README.md            ← Ce fichier (index)
├── RAPPORT.md           ← Rapport de projet complet (PFA)
├── PRESENTATION.md      ← Présentation Marp (slides)
└── uml/
    ├── README.md        ← Instructions de rendu PlantUML
    ├── cas-utilisation.puml
    ├── diagramme-classes.puml
    ├── diagramme-activite.puml
    ├── diagramme-sequence.puml
    └── architecture.puml
```

---

## Fichiers et leur usage

| Fichier | Type | Description |
|---------|------|-------------|
| `RAPPORT.md` | Markdown | Rapport académique complet (~40 pages) : contexte, analyse, conception UML, étude technique, réalisation, conclusion, bibliographie |
| `PRESENTATION.md` | Marp Markdown | Deck de présentation soutenance (~15 slides) |
| `uml/cas-utilisation.puml` | PlantUML | Diagramme de cas d'utilisation (Client + Administrateur) |
| `uml/diagramme-classes.puml` | PlantUML | Diagramme de classes des 4 entités JPA + énumérations |
| `uml/diagramme-activite.puml` | PlantUML | Activité : cycle de vie complet d'une demande |
| `uml/diagramme-sequence.puml` | PlantUML | Séquence : création d'une demande avec photo |
| `uml/architecture.puml` | PlantUML | Architecture globale (composants + déploiement) |

---

## Comment rendre les diagrammes UML

### Option rapide — plantuml.com
1. Aller sur https://www.plantuml.com/plantuml/uml/
2. Coller le contenu d'un fichier `.puml`
3. Cliquer **Submit** — export PNG/SVG disponible

### Option VS Code
1. Installer l'extension **PlantUML** (identifiant : `jebbs.plantuml`)
2. Ouvrir un fichier `.puml`
3. Appuyer sur `Alt+D` pour la prévisualisation
4. Clic droit > **Export Current Diagram** pour PNG/SVG

### Option CLI
```bash
java -jar plantuml.jar docs/uml/*.puml
```

---

## Comment générer la présentation

La présentation utilise le format **[Marp](https://marp.app/)**.

### Via VS Code
1. Installer l'extension **Marp for VS Code**
2. Ouvrir `PRESENTATION.md`
3. Cliquer sur l'icône Marp en haut à droite pour prévisualiser
4. **Export** → PDF, PPTX ou HTML

### Via CLI Marp
```bash
# Installer Marp CLI (Node.js requis)
npm install -g @marp-team/marp-cli

# Exporter en PDF
marp docs/PRESENTATION.md --pdf

# Exporter en PowerPoint
marp docs/PRESENTATION.md --pptx

# Exporter en HTML
marp docs/PRESENTATION.md --html
```

---

## Comment lire le rapport

Le rapport `RAPPORT.md` est un fichier Markdown standard. Il peut être lu :

- **Directement dans VS Code** (prévisualisation Markdown intégrée : `Ctrl+Shift+V`)
- **Sur GitHub** : rendu automatique
- **Converti en PDF** via l'extension VS Code **Markdown PDF** ou **Pandoc** :
  ```bash
  pandoc docs/RAPPORT.md -o RAPPORT.pdf --pdf-engine=xelatex
  ```

Les diagrammes PlantUML sont inclus dans le rapport en blocs de code fencés ` ```plantuml `. Pour les rendre inline dans le PDF, utiliser le plugin Pandoc-plantuml-filter ou les exporter séparément et les insérer comme images.

---

## Démarrage rapide du projet

```bash
# Cloner le dépôt
git clone <url-du-repo>

# Démarrer l'ensemble (DB + Backend + Dashboard)
cp .env.example .env     # puis renseignez APP_JWT_SECRET et APP_ADMIN_PASSWORD
docker compose up --build

# Accès
# API Swagger :  http://localhost:8080/swagger-ui.html
# Dashboard :    http://localhost:3000
#   Login admin: admin@tapisserie.com / votre APP_ADMIN_PASSWORD
```

Variable optionnelle pour activer les suggestions IA OpenAI :
```bash
OPENAI_API_KEY=sk-... docker compose up --build
```
