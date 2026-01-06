package org.example.servicecar.web;

import org.example.servicecar.entities.Client;
import org.example.servicecar.services.ClientApi;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST de test pour vérifier la communication inter-services.
 * Permet de tester la connectivité avec le service client via WebClient.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@RestController
@RequestMapping("/api/test")
public class TestController {
    
    /** API pour la communication avec le service client */
    private final ClientApi apiClient;

    /**
     * Constructeur avec injection de dépendance.
     * 
     * @param apiClient l'API client pour les appels inter-services
     */
    public TestController(ClientApi apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Endpoint de test pour récupérer un client par son identifiant.
     * Utilisé pour vérifier que la communication WebClient fonctionne.
     * 
     * @param identifiant l'identifiant du client à récupérer
     * @return le client trouvé ou null si non existant
     */
    @GetMapping("/client/{id}")
    public Client testerRecuperationClient(@PathVariable("id") Long identifiant) {
        // Test de l'appel vers le service client
        return apiClient.findClientById(identifiant);
    }
}
