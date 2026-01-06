package org.example.serviceclient;

import jakarta.persistence.*;

/**
 * Entité représentant un client dans le système.
 * Cette classe est mappée à une table dans la base de données.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@Entity
public class Client {
    
    /** Identifiant unique du client */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identifiant;
    
    /** Nom complet du client */
    private String nomComplet;
    
    /** Âge du client */
    private Float ageClient;

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Client() {
    }

    /**
     * Constructeur avec tous les paramètres.
     * 
     * @param identifiant l'identifiant unique du client
     * @param nomComplet le nom complet du client
     * @param ageClient l'âge du client
     */
    public Client(Long identifiant, String nomComplet, Float ageClient) {
        this.identifiant = identifiant;
        this.nomComplet = nomComplet;
        this.ageClient = ageClient;
    }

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
