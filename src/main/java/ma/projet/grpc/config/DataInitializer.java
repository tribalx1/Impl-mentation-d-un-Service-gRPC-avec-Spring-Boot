package ma.projet.grpc.config;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Initialiseur de données pour charger les comptes de test au démarrage.
 * 
 * Ce composant vérifie si la base de données est vide et, si c'est le cas,
 * crée automatiquement 5 comptes bancaires de test avec différents types et soldes.
 */
@Component
public class DataInitializer implements CommandLineRunner {
    
    /**
     * Repository pour accéder et persister les comptes.
     */
    private final CompteRepository compteRepository;
    
    /**
     * Constructeur avec injection du repository.
     *
     * @param compteRepository Le repository des comptes
     */
    public DataInitializer(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }
    
    /**
     * Méthode exécutée au démarrage de l'application.
     * 
     * Initialise les données de test si la base de données est vide.
     *
     * @param args Arguments de ligne de commande (non utilisés)
     * @throws Exception En cas d'erreur lors de l'initialisation
     */
    @Override
    public void run(String... args) throws Exception {
        // Vérifie si les données ont déjà été initialisées
        if (compteRepository.count() == 0) {
            // Crée le premier compte courant avec 5000 euros
            Compte compte1 = new Compte();
            compte1.setSolde(5000.0f);
            compte1.setDateCreation("2024-01-15");
            compte1.setType("COURANT");
            compteRepository.save(compte1);
            
            // Crée un compte d'épargne avec 10000 euros
            Compte compte2 = new Compte();
            compte2.setSolde(10000.0f);
            compte2.setDateCreation("2024-02-20");
            compte2.setType("EPARGNE");
            compteRepository.save(compte2);
            
            // Crée un deuxième compte courant avec 2500 euros
            Compte compte3 = new Compte();
            compte3.setSolde(2500.0f);
            compte3.setDateCreation("2024-03-10");
            compte3.setType("COURANT");
            compteRepository.save(compte3);
            
            // Crée un deuxième compte d'épargne avec 15000 euros
            Compte compte4 = new Compte();
            compte4.setSolde(15000.0f);
            compte4.setDateCreation("2024-04-05");
            compte4.setType("EPARGNE");
            compteRepository.save(compte4);
            
            // Crée un troisième compte courant avec 7500 euros
            Compte compte5 = new Compte();
            compte5.setSolde(7500.0f);
            compte5.setDateCreation("2024-05-12");
            compte5.setType("COURANT");
            compteRepository.save(compte5);
            
            // Affiche un message de confirmation
            System.out.println("Données initiales chargées: " + compteRepository.count() + " comptes bancaires créés");
        }
    }
}
