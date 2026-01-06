package org.example.serviceclient;

import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des clients.
 * Expose les endpoints pour les opérations CRUD sur les clients.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {
    
    /** Dépôt pour l'accès aux données des clients */
    private final ClientRepository depotClient;

    /**
     * Constructeur avec injection de dépendance.
     * 
     * @param depotClient le dépôt de clients
     */
    public ClientController(ClientRepository depotClient) {
        this.depotClient = depotClient;
    }

    /**
     * Récupère la liste de tous les clients.
     * 
     * @return la liste complète des clients
     */
    @GetMapping
    public List<Client> recupererTousLesClients() {
        return depotClient.findAll();
    }

    /**
     * Récupère un client par son identifiant.
     * 
     * @param identifiant l'identifiant du client recherché
     * @return le client trouvé ou null si non existant
     */
    @GetMapping("/{id}")
    public Client recupererParId(@PathVariable("id") Long identifiant) {
        return depotClient.findById(identifiant).orElse(null);
    }

    /**
     * Enregistre un nouveau client.
     * 
     * @param client le client à enregistrer
     * @return le client enregistré avec son identifiant généré
     */
    @PostMapping
    public Client enregistrerClient(@RequestBody Client client) {
        return depotClient.save(client);
    }
}