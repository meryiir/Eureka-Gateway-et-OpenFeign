# SERVICE-VOITURE

Microservice de gestion des voitures qui communique avec SERVICE-CLIENT via OpenFeign.

## Configuration

- Port: 8089
- Service Name: SERVICE-VOITURE
- Eureka: http://localhost:8761/eureka/

## Endpoints

- GET `/voitures` - Liste toutes les voitures
- GET `/voitures/{id}` - Récupère une voiture par ID
- GET `/voitures/client/{id}` - Récupère les voitures d'un client
- POST `/voitures/{clientId}` - Crée une nouvelle voiture pour un client
- PUT `/voitures/{id}` - Met à jour une voiture

## Communication

Le service utilise OpenFeign pour communiquer avec SERVICE-CLIENT via l'interface `ClientService`.

