# TP 20: Architecture Micro-services avec RestTemplate

Compte rendu de l'atelier sur l'architecture Micro-services utilisant Spring Cloud, Eureka, et une Gateway.

## Architecture du Projet
Ce projet se compose de plusieurs micro-services interconnectés :
- **Eureka Server** : Serveur d'enregistrement et de découverte de services.
- **Gateway Service** : Point d'entrée unique (API Gateway) pour router les requêtes.
- **Client Service** : Gestion des clients.
- **Voiture Service** : Gestion des voitures.

## Déroulement et Captures d'écran

Les étapes clés de la mise en place et du test de l'architecture, présentées chronologiquement :

### 1. Démarrage et Configuration Initiale
Mise en place de l'environnement et lancement des premiers services.

![Configuration Initiale](screens/2026-01-01_07h59_03.png)

### 2. Démarrage du Serveur Eureka
Le serveur Eureka est opérationnel pour l'enregistrement des services.

![Eureka Server](screens/2026-01-01_08h19_17.png)

### 3. Enregistrement des Services
Les micro-services Client et Voiture s'enregistrent auprès d'Eureka.

![Services Registered 1](screens/2026-01-01_08h50_55.png)
![Services Registered 2](screens/2026-01-01_08h51_20.png)

### 4. Configuration de la Gateway
Mise en place de la Gateway pour le routage dynamique.

![Gateway Config](screens/2026-01-01_09h16_39.png)

### 5. Vérification des Routes
Test des routes exposées par la Gateway.

![Route Testing](screens/2026-01-01_09h34_35.png)

### 6. Tests Fonctionnels et Base de Données
Vérification des données et interactions entre les services via RestTemplate.

![Data Verification 1](screens/2026-01-01_10h25_40.png)
![Data Verification 2](screens/2026-01-01_10h26_39.png)

### 7. Résultat Final
Validation finale de l'architecture et des réponses API.

![Final Result 1](screens/2026-01-01_10h32_47.png)
![Final Result 2](screens/2026-01-01_10h33_07.png)
