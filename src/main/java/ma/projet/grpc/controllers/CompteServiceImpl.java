package ma.projet.grpc.controllers;

import io.grpc.stub.StreamObserver;
import ma.projet.grpc.services.CompteService;
import ma.projet.grpc.stubs.*;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.stream.Collectors;

/**
 * Implémentation du service gRPC pour la gestion des comptes bancaires.
 * 
 * Ce service gère les appels RPC provenant des clients gRPC et les traite
 * en utilisant la logique métier du CompteService.
 */
@GrpcService
public class CompteServiceImpl extends CompteServiceGrpc.CompteServiceImplBase {
    
    /**
     * Service métier pour les opérations sur les comptes.
     */
    private final CompteService compteService;
    
    /**
     * Constructeur avec injection du service métier.
     *
     * @param compteService Le service de gestion des comptes
     */
    public CompteServiceImpl(CompteService compteService) {
        this.compteService = compteService;
    }
    
    /**
     * Récupère la liste complète de tous les comptes bancaires.
     *
     * @param request La requête gRPC vide
     * @param responseObserver Observer pour envoyer la réponse
     */
    @Override
    public void allComptes(GetAllComptesRequest request, StreamObserver<GetAllComptesResponse> responseObserver) {
        // Récupère tous les comptes et les convertit au format gRPC
        var comptes = compteService.findAllComptes().stream()
            .map(compte -> Compte.newBuilder()
                .setId(compte.getId())
                .setSolde(compte.getSolde())
                .setDateCreation(compte.getDateCreation())
                .setType(TypeCompte.valueOf(compte.getType()))
                .build())
            .collect(Collectors.toList());
        
        // Construit et envoie la réponse
        responseObserver.onNext(GetAllComptesResponse.newBuilder()
            .addAllComptes(comptes).build());
        responseObserver.onCompleted();
    }
    
    /**
     * Récupère un compte spécifique par son identifiant.
     *
     * @param request La requête contenant l'identifiant du compte
     * @param responseObserver Observer pour envoyer la réponse
     */
    @Override
    public void compteById(GetCompteByIdRequest request, StreamObserver<GetCompteByIdResponse> responseObserver) {
        // Récupère le compte par son ID
        var compteEntity = compteService.findCompteById(request.getId());
        
        if (compteEntity != null) {
            // Convertit le compte au format gRPC
            var grpcCompte = Compte.newBuilder()
                .setId(compteEntity.getId())
                .setSolde(compteEntity.getSolde())
                .setDateCreation(compteEntity.getDateCreation())
                .setType(TypeCompte.valueOf(compteEntity.getType()))
                .build();
            
            // Envoie la réponse avec le compte trouvé
            responseObserver.onNext(GetCompteByIdResponse.newBuilder()
                .setCompte(grpcCompte).build());
        } else {
            // Envoie une erreur si le compte n'existe pas
            responseObserver.onError(new Throwable("Compte non trouvé"));
        }
        responseObserver.onCompleted();
    }
    
    /**
     * Calcule les statistiques financières globales des comptes.
     *
     * @param request La requête gRPC vide
     * @param responseObserver Observer pour envoyer la réponse
     */
    @Override
    public void totalSolde(GetTotalSoldeRequest request, StreamObserver<GetTotalSoldeResponse> responseObserver) {
        // Récupère tous les comptes pour calculer les statistiques
        var comptes = compteService.findAllComptes();
        int count = comptes.size();
        
        // Calcule la somme des soldes
        float sum = 0;
        for (var compte : comptes) {
            sum += compte.getSolde();
        }
        
        // Calcule la moyenne des soldes
        float average = count > 0 ? sum / count : 0;
        
        // Crée les statistiques gRPC
        SoldeStats stats = SoldeStats.newBuilder()
            .setCount(count)
            .setSum(sum)
            .setAverage(average)
            .build();
        
        // Envoie la réponse avec les statistiques
        responseObserver.onNext(GetTotalSoldeResponse.newBuilder().setStats(stats).build());
        responseObserver.onCompleted();
    }
    
    /**
     * Crée un nouveau compte bancaire.
     *
     * @param request La requête contenant les informations du compte à créer
     * @param responseObserver Observer pour envoyer la réponse
     */
    @Override
    public void saveCompte(SaveCompteRequest request, StreamObserver<SaveCompteResponse> responseObserver) {
        // Récupère les informations du compte depuis la requête
        var compteReq = request.getCompte();
        var compte = new ma.projet.grpc.entities.Compte();
        
        // Remplit l'entité avec les données reçues
        compte.setSolde(compteReq.getSolde());
        compte.setDateCreation(compteReq.getDateCreation());
        compte.setType(compteReq.getType().name());
        
        // Sauvegarde le compte en base de données
        var savedCompte = compteService.saveCompte(compte);
        
        // Convertit le compte sauvegardé au format gRPC
        var grpcCompte = Compte.newBuilder()
            .setId(savedCompte.getId())
            .setSolde(savedCompte.getSolde())
            .setDateCreation(savedCompte.getDateCreation())
            .setType(TypeCompte.valueOf(savedCompte.getType()))
            .build();
        
        // Envoie la réponse avec le compte créé
        responseObserver.onNext(SaveCompteResponse.newBuilder()
            .setCompte(grpcCompte).build());
        responseObserver.onCompleted();
    }
}
