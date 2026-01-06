package org.example.servicecar.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration du WebClient pour les appels inter-services.
 * Cette classe configure un WebClient avec équilibrage de charge
 * pour permettre la découverte automatique des services via Eureka.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
@Configuration
public class WebClientConfig {
    
    /**
     * Crée un constructeur WebClient avec équilibrage de charge.
     * L'annotation @LoadBalanced permet d'utiliser les noms de service
     * Eureka à la place des adresses IP directes.
     * 
     * @return le constructeur WebClient configuré
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder constructeurWebClient() {
        return WebClient.builder();
    }
}
