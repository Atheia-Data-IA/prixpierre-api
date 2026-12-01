# prixpierre-api

API REST de **PrixPierre**, un SaaS **fictif** de données immobilières créé par Atheïa pour la formation « Claude AI pour la tech Flash ». Les données sont générées : elles ne décrivent aucun bien réel.

## Stack

Java 21, Spring Boot 4, Spring JDBC (`JdbcClient`), base H2 en mémoire initialisée au démarrage avec `schema.sql` et `data.sql`, tests MockMvc.

## Lancer

```
./mvnw test             # tests (mvnw.cmd sous Windows)
./mvnw spring-boot:run  # API sur http://localhost:8080
```

## Routes

| Méthode | Route | Description |
| :- | :- | :- |
| GET | `/annonces` | Liste des annonces, de la plus récente à la plus ancienne ; filtre optionnel `?ville=Lyon` |
| GET | `/annonces/{id}` | Détail d'une annonce ; 404 si elle n'existe pas |

## Données

- Table `annonce` : 40 annonces.
- Table `historique_prix` : changements de prix affichés pour 16 annonces. **Aucune route ne l'expose pour l'instant.**

Le front Angular est dans le dépôt `prixpierre-web`, les données complètes et les outils d'analyse dans `prixpierre-data`.
