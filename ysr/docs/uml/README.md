# Diagrammes UML — Tapisserie App

Ce dossier contient les diagrammes UML au format PlantUML (`.puml`).

## Fichiers

| Fichier | Type | Description |
|---------|------|-------------|
| `cas-utilisation.puml` | Cas d'utilisation | Acteurs Client et Administrateur avec tous les cas |
| `diagramme-classes.puml` | Classes | Les 4 entités JPA + énumérations + relations |
| `diagramme-activite.puml` | Activité | Flux complet de création et traitement d'une demande |
| `diagramme-sequence.puml` | Séquence | Scénario "Client crée une demande avec photo" |
| `architecture.puml` | Composants | Architecture 3-tiers : Mobile / Admin / Backend / BDD / OpenAI |

## Comment rendre les diagrammes

### Option 1 — plantuml.com (aucune installation)
1. Ouvrir [https://www.plantuml.com/plantuml/uml/](https://www.plantuml.com/plantuml/uml/)
2. Coller le contenu du fichier `.puml`
3. Cliquer sur **Submit**

### Option 2 — Extension VS Code
1. Installer l'extension **PlantUML** (jebbs.plantuml)
2. Ouvrir un fichier `.puml`
3. Appuyer sur `Alt+D` pour prévisualiser
4. Clic droit > **Export Current Diagram** pour exporter en PNG/SVG

### Option 3 — CLI PlantUML (Java requis)
```bash
java -jar plantuml.jar *.puml
```
Génère des fichiers PNG dans le même dossier.

### Option 4 — Docker
```bash
docker run --rm -v $(pwd):/work think/plantuml /work/*.puml
```
