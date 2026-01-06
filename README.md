# Microservices - Architecture complète

Ce dossier contient tous les microservices de l'application.

## Images de l'architecture

### GateWay - Images

![GateWay Image 1](GateWay/img/1.png)

![GateWay Image 2](GateWay/img/2.png)

### Client - Images

![Client Image 1](Client/img/1.png)

![Client Image 2](Client/img/2.png)

![Client Image 3](Client/img/3.png)

![Client Image 4](Client/img/4.png)

![Client Image 5](Client/img/5.png)

### Orchestration de microservices - Images

![Orchestration Image 1](../Orchestration%20de%20microservices/img/1.png)

## Structure

```
Microservices/
├── GateWay/          # Service Gateway (port 8888)
├── Client/           # Service Client (port 8088)
└── Voiture/          # Service Voiture (port 8089)
```

## Services

### 1. GateWay (Spring Cloud Gateway)
- **Port**: 8888
- **Service Name**: Gateway
- **Description**: Gateway API qui route les requêtes vers les microservices
- **Routes configurées**:
  - `/clients/**` → SERVICE-CLIENT
  - `/client/**` → SERVICE-CLIENT
  - `/voitures/**` → SERVICE-VOITURE
  - `/SERVICE-CLIENT/**` → SERVICE-CLIENT (routage dynamique)
  - `/SERVICE-VOITURE/**` → SERVICE-VOITURE (routage dynamique)

### 2. Client (SERVICE-CLIENT)
- **Port**: 8088
- **Service Name**: SERVICE-CLIENT
- **Description**: Microservice de gestion des clients
- **Endpoints**:
  - GET `/clients` - Liste tous les clients
  - GET `/client/{id}` - Récupère un client par ID

### 3. Voiture (SERVICE-VOITURE)
- **Port**: 8089
- **Service Name**: SERVICE-VOITURE
- **Description**: Microservice de gestion des voitures
- **Communication**: Utilise OpenFeign pour communiquer avec SERVICE-CLIENT
- **Endpoints**:
  - GET `/voitures` - Liste toutes les voitures
  - GET `/voitures/{id}` - Récupère une voiture par ID
  - GET `/voitures/client/{id}` - Récupère les voitures d'un client
  - POST `/voitures/{clientId}` - Crée une nouvelle voiture
  - PUT `/voitures/{id}` - Met à jour une voiture

## Démarrage

1. **Eureka Server** (port 8761) - Doit être démarré en premier
2. **SERVICE-CLIENT** (port 8088)
3. **SERVICE-VOITURE** (port 8089)
4. **Gateway** (port 8888)

## Tests

### Via Gateway
- `http://localhost:8888/clients`
- `http://localhost:8888/client/1`
- `http://localhost:8888/voitures`
- `http://localhost:8888/SERVICE-CLIENT/clients`
- `http://localhost:8888/SERVICE-VOITURE/voitures`

### Directement
- `http://localhost:8088/clients`
- `http://localhost:8088/client/1`
- `http://localhost:8089/voitures`
- `http://localhost:8089/voitures/1`
- `http://localhost:8089/voitures/client/1`

## Technologies utilisées

- Spring Boot 4.0.1
- Spring Cloud 2025.1.0
- Spring Cloud Gateway (WebMVC)
- Netflix Eureka (Service Discovery)
- OpenFeign (Communication inter-services)
- H2 Database
- JPA/Hibernate
- Lombok
- Spring HATEOAS

