package ma.projet.grpc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal de démarrage de l'application gRPC pour la gestion bancaire.
 * 
 * Cette application fournit un service gRPC pour gérer les comptes bancaires
 * avec des opérations de consultation, création et calcul de statistiques.
 */
@SpringBootApplication
public class Grpc2Application {
    
    /**
     * Méthode principal pour démarrer l'application Spring Boot.
     *
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(Grpc2Application.class, args);
    }
}
