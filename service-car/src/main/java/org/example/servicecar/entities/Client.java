package org.example.servicecar.entities;

/**
 * Classe de transfert de données (DTO) représentant un client.
 * Utilisée pour recevoir les données du service client via WebClient.
 * Cette classe n'est pas persistée localement.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
public class Client {
    
    /** Identifiant unique du client */
    private Long identifiant;
    
    /** Nom complet du client */
    private String nomComplet;
    
    /** Âge du client */
    private Float ageClient;

    /**
     * Constructeur par défaut requis pour la désérialisation JSON.
     */
    public Client() {}

    // ==================== Accesseurs et Mutateurs ====================
    
    /** @return l'identifiant du client */
    public Long getId() { return identifiant; }
    
    /** @param identifiant le nouvel identifiant */
    public void setId(Long identifiant) { this.identifiant = identifiant; }
    
    /** @return le nom complet du client */
    public String getNom() { return nomComplet; }
    
    /** @param nomComplet le nouveau nom */
    public void setNom(String nomComplet) { this.nomComplet = nomComplet; }
    
    /** @return l'âge du client */
    public Float getAge() { return ageClient; }
    
    /** @param ageClient le nouvel âge */
    public void setAge(Float ageClient) { this.ageClient = ageClient; }
}
