package org.example.servicecar.web;

import org.example.servicecar.entities.Car;
import org.example.servicecar.repositories.CarRepository;
import org.example.servicecar.services.ClientApi;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des voitures.
 * Expose les endpoints pour les opérations CRUD sur les voitures.
 * Enrichit les données avec les informations client via WebClient.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@RestController
@RequestMapping("/api/cars")
public class CarController {
    
    /** Dépôt pour l'accès aux données des voitures */
    private final CarRepository depotVoiture;
    
    /** API pour la communication avec le service client */
    private final ClientApi apiClient;

    /**
     * Constructeur avec injection de dépendances.
     * 
     * @param depotVoiture le dépôt de voitures
     * @param apiClient l'API client pour les appels inter-services
     */
    public CarController(CarRepository depotVoiture, ClientApi apiClient) {
        this.depotVoiture = depotVoiture;
        this.apiClient = apiClient;
    }

    /**
     * Enregistre une nouvelle voiture.
     * 
     * @param voiture la voiture à enregistrer
     * @return la voiture enregistrée avec son identifiant généré
     */
    @PostMapping
    public Car enregistrerVoiture(@RequestBody Car voiture) {
        return depotVoiture.save(voiture);
    }

    /**
     * Récupère la liste de toutes les voitures avec leurs propriétaires.
     * Chaque voiture est enrichie avec les informations du client propriétaire.
     * 
     * @return la liste complète des voitures avec les données client
     */
    @GetMapping
    public List<Car> recupererToutesLesVoitures() {
        // Récupération de toutes les voitures depuis la base
        List<Car> listeVoitures = depotVoiture.findAll();
        
        // Enrichissement avec les données client via WebClient
        for (Car voiture : listeVoitures) {
            if (voiture.getClientId() != null) {
                voiture.setClient(apiClient.findClientById(voiture.getClientId()));
            }
        }
        return listeVoitures;
    }

    /**
     * Récupère les voitures appartenant à un client spécifique.
     * 
     * @param identifiantClient l'identifiant du client propriétaire
     * @return la liste des voitures du client avec ses informations
     */
    @GetMapping("/byClient/{clientId}")
    public List<Car> recupererVoituresParClient(@PathVariable("clientId") Long identifiantClient) {
        // Recherche des voitures par identifiant client
        List<Car> listeVoitures = depotVoiture.findByClientId(identifiantClient);
        
        // Enrichissement avec les données du propriétaire
        for (Car voiture : listeVoitures) {
            voiture.setClient(apiClient.findClientById(identifiantClient));
        }
        return listeVoitures;
    }
}
