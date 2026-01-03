package ma.projet.grpc.repositories;

import ma.projet.grpc.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de repository pour l'entité Compte.
 * 
 * Fournit des opérations CRUD (Create, Read, Update, Delete) pour
 * gérer les comptes bancaires en base de données via JPA.
 */
public interface CompteRepository extends JpaRepository<Compte, String> {
    // Les méthodes héritées de JpaRepository suffisent pour les opérations basiques
}
