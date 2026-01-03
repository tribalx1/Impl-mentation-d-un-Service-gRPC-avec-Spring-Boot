# Plateforme gRPC pour la Gestion Bancaire

## Description
Ce projet implémente une plateforme de gestion bancaire utilisant gRPC (Remote Procedure Call) avec Spring Boot. 
Il fournit des services pour gérer les comptes bancaires (compte courant et compte épargne) avec des opérations 
de consultation, création et calcul de statistiques financières.

## Fonctionnalités Principales
- **Gestion des Comptes**: Créer, consulter et lister les comptes bancaires
- **Types de Comptes**: Support des comptes courants et comptes d'épargne
- **Statistiques Financières**: Calcul du solde total, somme et moyenne
- **API gRPC**: Interface de communication efficace et haute performance
- **Persistance**: Stockage des données avec une base de données H2

## Architecture Technique
- **Framework**: Spring Boot 3.1.0
- **Langage**: Java 17
- **Protocole**: gRPC avec Protocol Buffers v3
- **Base de Données**: H2 (in-memory)
- **ORM**: JPA/Hibernate
- **Serveur gRPC**: Netty (port 9090)

## Structure du Projet
```
src/
├── main/
│   ├── java/ma/projet/grpc/
│   │   ├── Grpc2Application.java          # Classe principal de démarrage
│   │   ├── config/
│   │   │   └── DataInitializer.java       # Initialisation des données de test
│   │   ├── controllers/
│   │   │   └── CompteServiceImpl.java      # Implémentation du service gRPC
│   │   ├── entities/
│   │   │   └── Compte.java                # Entité JPA pour les comptes
│   │   ├── repositories/
│   │   │   └── CompteRepository.java      # Interface d'accès aux données
│   │   └── services/
│   │       └── CompteService.java         # Logique métier
│   └── resources/
│       ├── CompteService.proto            # Définition des messages et services gRPC
│       └── application.properties         # Configuration de l'application
```

## Configuration
### Application Properties
```properties
grpc.server.port=9090                                    # Port du serveur gRPC
spring.datasource.url=jdbc:h2:mem:testdb                 # URL de la base de données H2
spring.jpa.hibernate.ddl-auto=update                     # Création/mise à jour automatique des tables
spring.h2.console.enabled=true                           # Activation de la console H2
```

## Démarrage de l'Application
```bash
# Compiler le projet
mvn clean compile

# Générer les stubs gRPC
mvn protobuf:compile protobuf:compile-custom

# Exécuter l'application
mvn spring-boot:run
```

## Accès à la Console H2
- **URL**: http://localhost:8080/h2-console
- **Driver**: org.h2.Driver
- **JDBC URL**: jdbc:h2:mem:testdb
- **Utilisateur**: sa
- **Mot de passe**: (vide)

## Services gRPC Disponibles

### AllComptes
Récupère la liste complète de tous les comptes bancaires.

### CompteById
Récupère les détails d'un compte spécifique par son identifiant.

### TotalSolde
Calcule les statistiques financières globales (nombre de comptes, somme des soldes, moyenne).

### SaveCompte
Crée un nouveau compte bancaire avec les informations fournies.

## Types de Données
### TypeCompte
- **COURANT** (0): Compte courant
- **EPARGNE** (1): Compte d'épargne

### Compte
Représente un compte bancaire avec:
- `id`: Identifiant unique (UUID généré automatiquement)
- `solde`: Montant disponible
- `dateCreation`: Date de création du compte
- `type`: Type de compte (COURANT ou EPARGNE)

## Données Initiales
L'application initialise automatiquement 5 comptes de test:
1. Compte courant: 5000€ (15/01/2024)
2. Compte épargne: 10000€ (20/02/2024)
3. Compte courant: 2500€ (10/03/2024)
4. Compte épargne: 15000€ (05/04/2024)
5. Compte courant: 7500€ (12/05/2024)

## Dépendances Clés
- Spring Boot Starter Data JPA
- Spring Boot Starter Web
- gRPC (Core, Protobuf, Netty)
- H2 Database
- Lombok
- Protocol Buffers

## Auteur
Plateforme développée pour démonstration des technologies gRPC avec Spring Boot

## License
MIT
