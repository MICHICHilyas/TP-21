package org.example.serviceclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Service Client.
 * Point d'entrée du microservice client qui gère les opérations CRUD sur les clients.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@SpringBootApplication
public class ServiceClientApplication {

    /**
     * Méthode principale qui démarre l'application Spring Boot.
     * 
     * @param arguments les arguments de ligne de commande
     */
    public static void main(String[] arguments) {
        // Lancement de l'application Spring Boot
        SpringApplication.run(ServiceClientApplication.class, arguments);
    }

}
