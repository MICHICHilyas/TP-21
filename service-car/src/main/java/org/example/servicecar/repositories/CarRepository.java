package org.example.servicecar.repositories;

import org.example.servicecar.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Interface de dépôt pour l'entité Voiture.
 * Fournit les opérations CRUD standard via JpaRepository
 * ainsi que des méthodes de recherche personnalisées.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
public interface CarRepository extends JpaRepository<Car, Long> {
    
    /**
     * Recherche toutes les voitures appartenant à un client donné.
     * 
     * @param identifiantClient l'identifiant du client propriétaire
     * @return la liste des voitures du client
     */
    List<Car> findByClientId(Long identifiantClient);
}