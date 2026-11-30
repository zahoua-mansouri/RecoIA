
# RecoIA — Architecture du système

## 1. Architecture générale

RecoIA utilise une architecture microservices composée de 7 services :
3 services techniques et 4 services métier.

## 2. Services techniques

| Service | Port | Technologie | Responsabilité |
|---|---:|---|---|
| Config Service | 8888 | Spring Cloud Config | Configuration centralisée |
| Discovery Service | 8761 | Netflix Eureka | Découverte des services |
| Gateway Service | 8080 | Spring Cloud Gateway | Routage et sécurité |

## 3. Services métier

| Service | Port | Responsabilité |
|---|---:|---|
| User Service | 8081 | Authentification et profils |
| Catalog Service | 8082 | Gestion des formations |
| Interaction Service | 8083 | Activités et retours |
| Recommendation Service | 8084 | Recommandations IA |

## 4. Communication

- REST : opérations classiques.
- GraphQL : exploration du catalogue.
- gRPC : communication interne entre Recommendation Service et Interaction Service.

## 5. Intelligence artificielle

Le moteur de recommandation utilise :
- TF-IDF
- Similarité cosinus
- Pondération des préférences
- Historique des interactions
- Retours positifs et négatifs

## 6. Base de données

PostgreSQL avec des bases de données séparées par service métier.

## 7. Frontend

Angular avec deux espaces :
- Espace étudiant
- Espace administrateur
