package org.example.serviceclient;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de dépôt pour l'entité Client.
 * Fournit les opérations CRUD standard via JpaRepository.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
public interface ClientRepository extends JpaRepository<Client, Long> {
    // Les méthodes CRUD de base sont héritées de JpaRepository
}
