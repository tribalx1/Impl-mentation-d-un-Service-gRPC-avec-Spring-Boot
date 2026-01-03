package ma.projet.grpc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

/**
 * Entité représentant un compte bancaire.
 * 
 * Cette classe mappe les comptes bancaires stockés en base de données.
 * Chaque compte possède un identifiant unique, un solde, une date de création
 * et un type (compte courant ou compte d'épargne).
 */
@Entity
public class Compte {
    
    /**
     * Identifiant unique du compte généré automatiquement en UUID.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    /**
     * Montant disponible du compte en euros.
     */
    private float solde;
    
    /**
     * Date de création du compte au format YYYY-MM-DD.
     */
    private String dateCreation;
    
    /**
     * Type de compte: COURANT ou EPARGNE.
     */
    private String type;
    
    // Getters et Setters
    
    /**
     * Récupère l'identifiant unique du compte.
     *
     * @return L'identifiant unique
     */
    public String getId() {
        return id;
    }
    
    /**
     * Définit l'identifiant unique du compte.
     *
     * @param id L'identifiant à définir
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * Récupère le solde du compte.
     *
     * @return Le solde en euros
     */
    public float getSolde() {
        return solde;
    }
    
    /**
     * Définit le solde du compte.
     *
     * @param solde Le solde en euros
     */
    public void setSolde(float solde) {
        this.solde = solde;
    }
    
    /**
     * Récupère la date de création du compte.
     *
     * @return La date de création
     */
    public String getDateCreation() {
        return dateCreation;
    }
    
    /**
     * Définit la date de création du compte.
     *
     * @param dateCreation La date de création
     */
    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    /**
     * Récupère le type de compte.
     *
     * @return Le type de compte (COURANT ou EPARGNE)
     */
    public String getType() {
        return type;
    }
    
    /**
     * Définit le type de compte.
     *
     * @param type Le type de compte
     */
    public void setType(String type) {
        this.type = type;
    }
}
