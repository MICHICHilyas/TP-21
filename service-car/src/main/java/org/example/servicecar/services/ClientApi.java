package org.example.servicecar.services;

import org.example.servicecar.entities.Client;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Service pour la communication avec le microservice Client.
 * Utilise WebClient pour effectuer des appels HTTP réactifs
 * vers le service client enregistré sur Eureka.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@Service
public class ClientApi {
    
    /** Constructeur de WebClient avec équilibrage de charge */
    private final WebClient.Builder constructeurWebClient;

    /**
     * Constructeur avec injection de dépendance.
     * 
     * @param constructeurWebClient le constructeur WebClient configuré avec LoadBalancer
     */
    public ClientApi(WebClient.Builder constructeurWebClient) {
        this.constructeurWebClient = constructeurWebClient;
    }

    /**
     * Recherche un client par son identifiant via le service client.
     * L'appel est effectué de manière synchrone (bloquant).
     * 
     * @param identifiant l'identifiant du client recherché
     * @return le client trouvé ou null si non existant
     */
    public Client findClientById(Long identifiant) {
        // Appel HTTP GET vers le service client via Eureka
        return constructeurWebClient.build()
                .get()
                .uri("http://SERVICE-CLIENT/api/clients/" + identifiant)
                .retrieve()
                .bodyToMono(Client.class)
                .block();
    }
}