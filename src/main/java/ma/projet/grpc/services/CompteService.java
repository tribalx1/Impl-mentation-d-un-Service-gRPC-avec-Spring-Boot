package ma.projet.grpc.services;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service métier pour la gestion des comptes bancaires.
 * 
 * Contient la logique applicative pour les opérations sur les comptes:
 * consultation, création et recherche. Ce service fait l'intermédiaire
 * entre les contrôleurs gRPC et la couche de persistance.
 */
@Service
public class CompteService {
    
    /**
     * Repository pour accéder aux données des comptes.
     */
    private final CompteRepository compteRepository;
    
    /**
     * Constructeur avec injection de dépendances.
     *
     * @param compteRepository Le repository des comptes
     */
    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }
    
    /**
     * Récupère tous les comptes bancaires.
     *
     * @return Liste complète des comptes
     */
    public List<Compte> findAllComptes() {
        return compteRepository.findAll();
    }
    
    /**
     * Récupère un compte spécifique par son identifiant.
     *
     * @param id L'identifiant du compte à récupérer
     * @return Le compte correspondant, ou null s'il n'existe pas
     */
    public Compte findCompteById(String id) {
        return compteRepository.findById(id).orElse(null);
    }
    
    /**
     * Sauvegarde un compte (création ou mise à jour).
     *
     * @param compte Le compte à sauvegarder
     * @return Le compte sauvegardé avec son identifiant généré
     */
    public Compte saveCompte(Compte compte) {
        return compteRepository.save(compte);
    }
}
