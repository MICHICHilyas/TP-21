package org.example.servicecar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Service Voiture.
 * Point d'entrée du microservice voiture qui gère les opérations CRUD sur les voitures.
 * Ce service utilise WebClient pour communiquer avec le service client.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@SpringBootApplication
public class ServiceCarApplication {

    /**
     * Méthode principale qui démarre l'application Spring Boot.
     * 
     * @param arguments les arguments de ligne de commande
     */
    public static void main(String[] arguments) {
        // Lancement de l'application Spring Boot
        SpringApplication.run(ServiceCarApplication.class, arguments);
    }

}
