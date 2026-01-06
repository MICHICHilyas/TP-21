package org.example.servicecar.entities;

import jakarta.persistence.*;

/**
 * Entité représentant une voiture dans le système.
 * Cette classe est mappée à une table dans la base de données.
 * Chaque voiture est associée à un client via son identifiant.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@Entity
public class Car {
    
    /** Identifiant unique de la voiture */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identifiant;
    
    /** Marque de la voiture (ex: Renault, Peugeot) */
    private String marqueVoiture;
    
    /** Modèle de la voiture (ex: Clio, 308) */
    private String modeleVoiture;
    
    /** Identifiant du client propriétaire */
    private Long identifiantClient;
    
    /** Client propriétaire (non persisté, chargé via WebClient) */
    @Transient
    private Client clientProprietaire;

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Car() {}
    
    /**
     * Constructeur avec tous les paramètres.
     * 
     * @param identifiant l'identifiant de la voiture
     * @param marqueVoiture la marque de la voiture
     * @param modeleVoiture le modèle de la voiture
     * @param identifiantClient l'identifiant du client propriétaire
     */
    public Car(Long identifiant, String marqueVoiture, String modeleVoiture, Long identifiantClient) {
        this.identifiant = identifiant;
        this.marqueVoiture = marqueVoiture;
        this.modeleVoiture = modeleVoiture;
        this.identifiantClient = identifiantClient;
    }

    // ==================== Accesseurs et Mutateurs ====================
    
    /** @return l'identifiant de la voiture */
    public Long getId() { return identifiant; }
    
    /** @param identifiant le nouvel identifiant */
    public void setId(Long identifiant) { this.identifiant = identifiant; }
    
    /** @return la marque de la voiture */
    public String getMarque() { return marqueVoiture; }
    
    /** @param marqueVoiture la nouvelle marque */
    public void setMarque(String marqueVoiture) { this.marqueVoiture = marqueVoiture; }
    
    /** @return le modèle de la voiture */
    public String getModele() { return modeleVoiture; }
    
    /** @param modeleVoiture le nouveau modèle */
    public void setModele(String modeleVoiture) { this.modeleVoiture = modeleVoiture; }
    
    /** @return l'identifiant du client propriétaire */
    public Long getClientId() { return identifiantClient; }
    
    /** @param identifiantClient le nouvel identifiant client */
    public void setClientId(Long identifiantClient) { this.identifiantClient = identifiantClient; }
    
    /** @return le client propriétaire */
    public Client getClient() { return clientProprietaire; }
    
    /** @param clientProprietaire le nouveau client propriétaire */
    public void setClient(Client clientProprietaire) { this.clientProprietaire = clientProprietaire; }
}
