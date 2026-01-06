package org.example.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Classe principale du serveur Eureka.
 * Ce serveur agit comme registre de services pour l'architecture microservices.
 * Tous les microservices s'enregistrent auprès de ce serveur.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    /**
     * Méthode principale qui démarre le serveur Eureka.
     * 
     * @param arguments les arguments de ligne de commande
     */
    public static void main(String[] arguments) {
        // Démarrage du serveur de découverte de services
        SpringApplication.run(EurekaServerApplication.class, arguments);
    }

}
