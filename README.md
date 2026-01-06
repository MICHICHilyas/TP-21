# TP-21 : Architecture Microservices avec WebClient

## 📋 Description

Ce projet présente une architecture microservices utilisant **WebClient** pour la communication réactive et non-bloquante entre services. WebClient est le client HTTP moderne de Spring WebFlux, recommandé pour remplacer RestTemplate.

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                   Eureka Server                              │
│                    (Port 8761)                               │
└─────────────────────────┬───────────────────────────────────┘
                          │
          ┌───────────────┼───────────────┐
          │                               │
┌─────────┴─────────┐         ┌──────────┴────────┐
│  Service Client   │◄────────│  Service Voiture  │
│                   │ WebClient│                   │
└───────────────────┘  (Async) └───────────────────┘
```

## 🛠️ Technologies Utilisées

| Technologie | Description |
|-------------|-------------|
| Java 17+ | Langage de programmation |
| Spring Boot 3.x | Framework applicatif |
| Spring WebFlux | Programmation réactive |
| WebClient | Client HTTP non-bloquant |
| Project Reactor | Librairie réactive (Mono/Flux) |
| Eureka | Service Discovery |

## 📁 Structure du Projet

```
TP-21-Ilyas/
├── eureka-server/          # Serveur de découverte
│   ├── src/
│   └── build.gradle
├── service-client/         # Service Client (WebClient)
│   ├── src/
│   └── pom.xml
└── service-car/            # Service Voiture
    ├── src/
    └── pom.xml
```

## 🚀 Démarrage

```bash
# 1. Eureka Server
cd eureka-server && ./gradlew bootRun

# 2. Service Car
cd service-car && mvn spring-boot:run

# 3. Service Client
cd service-client && mvn spring-boot:run
```

## 🔧 Configuration WebClient

```java
@Configuration
public class WebClientConfig {
    
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
```

## 📡 Exemple d'Utilisation

```java
@Service
public class ClientService {
    
    private final WebClient.Builder webClientBuilder;
    
    public Mono<List<Voiture>> getVoituresClient(Long clientId) {
        return webClientBuilder.build()
            .get()
            .uri("http://service-car/voitures/client/{id}", clientId)
            .retrieve()
            .bodyToFlux(Voiture.class)
            .collectList();
    }
}
```

## ⚡ Avantages de WebClient

| Caractéristique | RestTemplate | WebClient |
|-----------------|--------------|-----------|
| Mode | Bloquant | Non-bloquant |
| Performance | Standard | Haute performance |
| Scalabilité | Limitée | Excellente |
| Programmation | Impérative | Réactive |
| Support | Maintenance | Actif |

## 🌐 Points d'Accès

| Service | Port |
|---------|------|
| Eureka | 8761 |
| Service Car | 8082 |
| Service Client | 8081 |

## ✨ Fonctionnalités

- ✅ Communication asynchrone non-bloquante
- ✅ Programmation réactive avec Mono/Flux
- ✅ Load Balancing réactif
- ✅ Meilleure gestion des ressources

## 📚 Types Réactifs

```java
// Mono : 0 ou 1 élément
Mono<Client> getClient(Long id);

// Flux : 0 à N éléments
Flux<Voiture> getVoitures();
```

## � Captures d'écran

### Eureka Dashboard
![Eureka](image.png)

### Services enregistrés
![Services](image-1.png)

### WebClient Configuration
![WebClient Config](image-2.png)

### Test API réactive
![Reactive API](image-3.png)

### Flux de données
![Flux](image-4.png)

### Mono response
![Mono](image-5.png)

### Performance comparison
![Performance](image-6.png)

### Architecture réactive
![Architecture](image-7.png)

### Logs asynchrones
![Logs](image-8.png)

## �👨‍💻 Auteur

**Ilyas MICHICH**

---
*Travail Pratique - Communication Réactive avec WebClient*
