# Distributed Order Management System

**Event-Driven Microservices Architecture | Spring Boot | CQRS | Event Sourcing**

## 1. Présentation du projet

Distributed Order Management System est une application distribuée conçue pour gérer le cycle de vie des commandes de produits à travers une architecture basée sur les microservices et orientée événements (*Event-Driven Architecture*).

Le système repose sur une séparation des responsabilités entre plusieurs services indépendants. Il adopte les patterns **CQRS (Command Query Responsibility Segregation)** et **Event Sourcing**, avec pour objectif de séparer les opérations de modification des données des opérations de consultation et de conserver l'historique des événements métier.

Le projet s'appuie sur l'écosystème Spring, une base de données MySQL, Axon Framework, Axon Server et Apache Kafka.

## 2. Architecture du système

L'architecture est organisée autour de microservices fonctionnels et de services techniques assurant la communication, la découverte et la configuration centralisée.

### Architecture technique

![Architecture technique](docs/Archi_Diagram.png)

### Diagramme de classes global

![Diagramme de classes](docs/Class_Diagram.png)

### Composants principaux

| Composant | Responsabilité |
|---|---|
| Customer-Service | Gestion des clients |
| Inventory-Service | Gestion des catégories et des produits |
| Order-Service | Gestion des commandes et de leurs lignes |
| API Gateway | Point d'entrée des API |
| Eureka Server | Découverte et enregistrement des services |
| Config Server | Centralisation de la configuration |
| Axon Server | Infrastructure de communication et stockage des événements Axon |
| Apache Kafka | Messagerie événementielle et future intégration analytique |
| MySQL | Persistance des données métier |

## 3. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 17 | Langage de développement |
| Spring Boot 4.2.0 | Développement des microservices |
| Spring Data JPA | Persistance et accès aux données |
| Spring WebMVC | API REST |
| Spring Cloud Gateway | Routage des requêtes |
| Netflix Eureka | Service Discovery |
| Spring Cloud Config | Configuration centralisée |
| MySQL 8.4 | Base de données relationnelle |
| Axon Framework 4.13.0 | Mise en place de CQRS et Event Sourcing |
| Axon Server | Infrastructure événementielle |
| Apache Kafka 7.8.0 | Broker de messagerie |
| ZooKeeper | Coordination de l'infrastructure Kafka |
| Docker | Conteneurisation de l'infrastructure |
| Maven | Gestion des dépendances et compilation |
| Postman | Tests des API REST |

## 4. Microservices fonctionnels

### 4.1 Customer-Service

Ce microservice est responsable de la gestion des clients.

Chaque client possède les attributs suivants :

- Identifiant unique.
- Nom.
- Adresse.
- Adresse e-mail.
- Numéro de téléphone.

Les opérations CRUD sont prises en charge par une architecture Spring Boot, Spring Data JPA et MySQL.

<details>
<summary>Responsabilités</summary>

- Création d'un client.
- Consultation des clients.
- Modification des informations d'un client.
- Suppression d'un client.

</details>

### 4.2 Inventory-Service

Ce microservice assure la gestion du catalogue de produits et des catégories.

**Category**

- ID
- Name
- Description

**Product**

- ID
- Name
- Price
- Stock Quantity
- Status
- Category

Les statuts possibles d'un produit sont :

- `DISPONIBLE`
- `RUPTURE`
- `PRODUCTION`
- `ABANDON`

La relation entre les produits et les catégories est implémentée avec une association JPA `ManyToOne`.

Les fonctionnalités CRUD des catégories et des produits ont été développées et vérifiées avec Postman.

**Exemples d'endpoints REST :**

| Méthode | Endpoint | Opération |
|---|---|---|
| GET | `/api/categories` | Lister les catégories |
| GET | `/api/categories/{id}` | Consulter une catégorie |
| POST | `/api/categories` | Créer une catégorie |
| PUT | `/api/categories/{id}` | Modifier une catégorie |
| DELETE | `/api/categories/{id}` | Supprimer une catégorie |
| GET | `/api/products` | Lister les produits |
| GET | `/api/products/{id}` | Consulter un produit |
| POST | `/api/products` | Créer un produit |
| PUT | `/api/products/{id}` | Modifier un produit |
| DELETE | `/api/products/{id}` | Supprimer un produit |

### 4.3 Order-Service

Ce microservice est destiné à gérer les commandes et leurs lignes.

Le modèle métier prévu comprend :

**Order**
- Identifiant de la commande.
- Date de commande.
- Date de livraison.
- Adresse de livraison.
- Client associé.
- Statut de la commande.

**OrderLine**
- Identifiant de la ligne.
- Produit associé.
- Quantité.
- Prix unitaire.
- Remise.

Les statuts métier prévus sont `CRÉÉ`, `ACTIVÉE`, `ABANDONNÉE`, `EN_PRÉPARATION`, `EXPÉDIÉE` et `LIVRÉE`.

L'implémentation complète de ce microservice reste à réaliser.

## 5. Infrastructure distribuée

Les services techniques suivants ont été déployés et vérifiés.

### 5.1 Service Discovery — Eureka

Eureka assure l'enregistrement et la découverte des services.

Interface : `http://localhost:8761`

![Eureka services](docs/eureka-registered-services.png)

### 5.2 Configuration centralisée — Config Server

Spring Cloud Config centralise les configurations des microservices.

Endpoint de vérification :

`http://localhost:8888/actuator/health`

La récupération de la configuration de Customer-Service a également été vérifiée.

![Configuration centralisée](docs/config_test_customer-service.png)

### 5.3 API Gateway

Spring Cloud Gateway constitue le point d'entrée des requêtes vers les services applicatifs.

Interface de santé :

`http://localhost:8084/actuator/health`

![API Gateway](docs/api-gateway.png)

### 5.4 Axon Server

Axon Server est déployé dans un conteneur Docker. Il fournit l'infrastructure nécessaire à l'intégration d'Axon Framework.

Interface d'administration :

`http://localhost:8024`

Port de communication : `8124`.

![Axon Server](docs/axon-server-dashboard.png)

### 5.5 Apache Kafka

Apache Kafka et ZooKeeper sont déployés avec Docker.

Broker accessible localement sur le port `9092`.

L'intégration des producteurs, consommateurs et traitements Kafka Streams reste à développer.

## 6. Persistance des données

Le système utilise MySQL 8.4 comme système de gestion de base de données.

Les bases métier sont organisées par microservice afin de favoriser l'isolation des données :

| Base de données | Service associé |
|---|---|
| `customer_db` | Customer-Service |
| `inventory_db` | Inventory-Service |
| `order_db` | Order-Service |

Inventory-Service utilise Hibernate et Spring Data JPA pour la génération et la gestion de son schéma relationnel.

## 7. Vérification et tests réalisés

Les premières fonctionnalités REST d'Inventory-Service ont été testées avec Postman.

Les scénarios vérifiés comprennent :

- Création d'une catégorie.
- Consultation des catégories.
- Modification et suppression d'une catégorie.
- Création d'un produit.
- Consultation des produits.
- Modification et suppression d'un produit.
- Vérification de l'association entre un produit et sa catégorie.

Les services Customer-Service et Inventory-Service ont également été compilés avec succès à l'aide de Maven.

## 8. Captures d'écran

Les captures suivantes présentent les principales preuves techniques de l'avancement actuel.

| Capture | Description |
|---|---|
| `Archi_Diagram.png` | Architecture technique globale |
| `Class_Diagram.png` | Modélisation des classes métier |
| `eureka-registered-services.png` | Enregistrement des services dans Eureka |
| `config_test_customer-service.png` | Vérification de Config Server |
| `api-gateway.png` | Vérification de l'API Gateway |
| `axon-server-dashboard.png` | Interface d'administration Axon Server |

**Exemples de tests fonctionnels :**

![Création d'une catégorie](docs/inventory-create-category.png)

*Création d'une catégorie avec Postman.*

![Création d'un produit](docs/cree-prod.png)

*Création d'un produit associé à une catégorie.*

![Consultation des produits](docs/consulter-prod.png)

*Consultation des produits enregistrés dans Inventory-Service.*

## 9. Installation et exécution

### Prérequis

- JDK 17
- Maven
- Docker Desktop
- MySQL 8.4
- IntelliJ IDEA ou un IDE Java
- Postman

### Démarrage de l'infrastructure

Démarrer les conteneurs nécessaires : MySQL, Axon Server, Kafka et ZooKeeper.

Les services d'infrastructure peuvent être vérifiés avec :

```bash
docker ps
```

### Compilation des microservices

Depuis le répertoire de chaque microservice :

```bash
mvn compile
```

### Démarrage des applications

Chaque microservice Spring Boot peut être démarré indépendamment :

```bash
mvn spring-boot:run
```

Les ports applicatifs configurés sont :

| Service | Port |
|---|---:|
| Customer-Service | 8081 |
| Inventory-Service | 8082 |
| Order-Service | 8083 |
| Eureka Server | 8761 |
| Config Server | 8888 |
| API Gateway | 8084 |
| Axon Server Dashboard | 8024 |
| Axon Server | 8124 |
| MySQL | 3306 |
| Kafka | 9092 |

Les paramètres de connexion à MySQL et aux autres composants doivent être configurés dans les fichiers `application.properties` correspondants.

## 10. Fonctionnalités en cours de développement

Le projet évolue progressivement vers une architecture entièrement événementielle.

Les prochaines étapes sont :

- Implémentation complète de CQRS et Event Sourcing avec Axon Framework dans les microservices.
- Création des Aggregates, Commands, Events et Query Handlers.
- Développement complet d'Order-Service et de la gestion des lignes de commande.
- Communication événementielle entre les microservices.
- Développement d'un service analytique avec Kafka Streams.
- Calcul du nombre et du montant total des commandes dans des fenêtres temporelles de cinq secondes.
- Développement de l'interface utilisateur avec React.
- Mise en place de l'authentification et de l'autorisation avec Keycloak et OAuth2/OIDC.
- Conteneurisation complète et déploiement global avec Docker Compose.

## 11. Objectif final

L'objectif est de disposer d'un système distribué, modulaire et évolutif, dans lequel les microservices communiquent de manière découplée grâce aux événements métier.

L'architecture finale combinera CQRS, Event Sourcing, Spring Cloud, Axon Server et Apache Kafka, avec une interface web centralisée et une infrastructure sécurisée et conteneurisée.

---

**Projet académique — Distributed Order Management System**

*Architecture distribuée basée sur les microservices et les événements.*