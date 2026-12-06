# ecom-ms-app

Application e-commerce en microservices : configuration, découverte, passerelle et facturation.

Dépôt : [abdoheddaya/ecom-ms-app](https://github.com/abdoheddaya/ecom-ms-app).

Ce dépôt reprend un projet existant avec autorisation. Les nouveaux commits décrivent l'import de cette version et sa documentation ; ils ne revendiquent pas la création du code d'origine. Les anciens commits et leurs auteurs sont conservés dans [la branche d'archive](https://github.com/abdoheddaya/ecom-ms-app/tree/archive/history-before-import-20261206215103). Voir [PROVENANCE.md](PROVENANCE.md).

## Prérequis et exécution

- JDK 21 recommandé ; les versions Java déclarées dans chaque pom.xml restent inchangées.
- Maven Wrapper fourni dans chaque service (pas besoin de Maven global).
- Docker Compose pour les dépendances lorsque le dépôt fournit un fichier compose.

Démarrer config-service, discovery-service, les services métier, puis gateway-service. Le serveur de configuration lit le dossier config-repo de ce dépôt sur GitHub ; CONFIG_GIT_URI permet de remplacer son URL.

Exécuter chaque service dans un terminal distinct, depuis son propre dossier :

```sh
# config-service
cd config-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# discovery-service
cd discovery-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# customer-service
cd customer-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# inventory-service
cd inventory-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# billing-service
cd billing-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.

# gateway-service
cd gateway-service
# Windows : .\mvnw.cmd test
./mvnw test
./mvnw spring-boot:run
# Après arrêt du service, revenir à la racine avant de choisir un autre service.
```

## Tests automatisés et configuration

Le test de `customer-service` dispose de ses propres propriétés de test
(`src/test/resources/application.properties`) : aucune connexion à un serveur
de configuration n'est nécessaire pour `mvnw test`. En exécution normale, lancer
`config-service` sur le port 9999 avant les services clients ; il charge
`config-repo` depuis ce dépôt GitHub.

## Droits et limites

Aucune licence de projet n'est fournie dans le dépôt source inspecté. Cette adaptation est publiée sur la base de l'autorisation de reprise, modification et publication déclarée par le responsable de ce dépôt. Elle n'ajoute aucune licence ni autorisation générale de réutilisation. Les avis de tiers restent applicables.

Les captures historiques ont été retirées de cette version pour ne pas republier de données personnelles ni de secrets de démonstration. Elles restent présentes dans l'historique archivé ; tout identifiant réel qui y aurait figuré doit être révoqué ou renouvelé.

Les identifiants et mots de passe de démonstration ne conviennent pas à la production. Le changement des espaces de noms Java peut rendre incompatibles d'anciens événements Axon sérialisés : utiliser un environnement de démonstration neuf ou prévoir une migration explicite, sans effacer les données existantes.

## Documentation technique conservée

# Application Micro-services de gestion de factures

## Objectif

Créer une application basée sur une **architecture micro-services** permettant de gérer des **factures** contenant des **produits** et appartenant à un **client**.

## Ressources

- [Partie 1](https://www.youtube.com/watch?v=kOVHzN8I8e8)
- [Partie 2](https://www.youtube.com/watch?v=-iM3J_mgqlM)
- [Service de configuration (vidéo)](https://www.youtube.com/watch?v=-G2rcLMO1gQ)
- [Dépôt GitHub de référence](https://github.com/mohamedYoussfi/micro-services-app)


## Architecture

```
                        ┌──────────────────────┐
                        │   Config Service     │
                        │ (config centralisée) │
                        └──────────┬───────────┘
                                   │
 Client ──► Gateway ──► ┌──────────┴───────────┐
          (Spring Cloud │  Discovery Service   │
            Gateway)    │      (Eureka)        │
                        └──────────┬───────────┘
                                   │
          ┌────────────────────────┼────────────────────────┐
          ▼                        ▼                        ▼
  customer-service         inventory-service         billing-service
     (clients)                (produits)         (factures, Open Feign)
                                                   │            │
                                                   └─► appelle ─┘
                                           customer-service & inventory-service
```

## Micro-services

| Service | Rôle |
|---|---|
| **customer-service** | Gestion des clients |
| **inventory-service** | Gestion des produits |
| **gateway-service** | Point d'entrée unique (Spring Cloud Gateway) |
| **discovery-service** | Annuaire Eureka (enregistrement et découverte des services) |
| **billing-service** | Gestion de la facturation, communication via **OpenFeign** |
| **config-service** | Configuration centralisée (Spring Cloud Config, dépôt Git) |

## Technologies

- Java / Spring Boot
- Spring Data JPA, Spring Data REST
- Spring Cloud Gateway
- Spring Cloud Netflix Eureka
- Spring Cloud OpenFeign
- Spring Cloud Config
- Spring Boot Actuator
- Base de données H2
- Lombok, Maven

---

## Travail réalisé

### 1. Micro-service `customer-service`

Gestion des clients (entité, repository, exposition REST) avec premiers tests.

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*
*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

### 2. Micro-service `inventory-service`

Gestion des produits, avec tests des endpoints.

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*
*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

### Actuator

Vérification de l'état de santé et des informations des services via Spring Boot Actuator.

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

### 3 & 4. Gateway Spring Cloud Gateway + configuration statique du routage

Mise en place de la Gateway et définition manuelle des routes vers les micro-services.

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

### 5. Annuaire Eureka Discovery Service

Les micro-services s'enregistrent automatiquement auprès d'Eureka.

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

### 6. Configuration dynamique des routes de la Gateway

Les routes sont générées dynamiquement à partir des services enregistrés dans Eureka (`DiscoveryClientRouteDefinitionLocator`).

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

### 7. Service de facturation `billing-service` avec OpenFeign

Le billing-service interroge `customer-service` et `inventory-service` grâce à des clients **OpenFeign** pour composer les factures (client + produits).

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*
*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*
*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

**Contrôleur REST :**

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

**Client par défaut (fallback) :**

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

### 8. Service de configuration (`config-service`)

Centralisation des fichiers de configuration des micro-services dans un dépôt Git.

*Capture historique omise : elle peut contenir des identifiants, des données personnelles ou des espaces de noms obsolètes. Voir le code et les exemples textuels.*

---

## Lancement du projet

> Respecter cet ordre de démarrage :

1. `config-service`
2. `discovery-service` (Eureka)
3. `customer-service`
4. `inventory-service`
5. `billing-service`
6. `gateway-service`

```bash
# Dans le dossier de chaque service
mvn spring-boot:run
```

### Ports (à adapter selon votre configuration)

| Service | Port |
|---|---|
| config-service | 9999 |
| discovery-service | 8761 |
| customer-service | 8081 |
| inventory-service | 8082 |
| billing-service | 8083 |
| gateway-service | 8888 |

### Exemples d'URL (via la Gateway)

```
GET http://localhost:8888/CUSTOMER-SERVICE/customers
GET http://localhost:8888/INVENTORY-SERVICE/products
GET http://localhost:8888/BILLING-SERVICE/fullBill/1
```

Dashboard Eureka : http://localhost:8761

---

## Structure du projet

```
micro-services-app/
├── config-service/
├── discovery-service/
├── gateway-service/
├── customer-service/
├── inventory-service/
├── billing-service/
└── README.md
```

## Auteur
