package tn.esprit.autolock.Services;

import tn.esprit.autolock.entities.Vehicule;
import tn.esprit.autolock.entities.enumeration.CategorieVehicule;
import tn.esprit.autolock.entities.enumeration.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);

    Vehicule modifierVehicule(Vehicule vehicule);

    void supprimerVehicule(Long id);

    List<Vehicule> recupererVehicules();

    // Scénario 1
    List<Vehicule> rechercherParMarque(String marque);

    // Scénario 2
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);

    // Scénario 3
    List<Vehicule> rechercherParStatut(StatutVehicule statut);
    List<Vehicule> rechercherVehiculesDisponibles();

    // Scénario 5
    List<Vehicule> rechercherParMarqueContient(String marque);

    // Scénario 6
    List<Vehicule> rechercherParModeleCommencePar(String prefix);

    // Scénario 8
    List<Vehicule> rechercherParTarifSuperieurA(BigDecimal tarif);

    // Scénario 9
    List<Vehicule> rechercherParTarifInferieurA(BigDecimal tarif);

    // Scénario 10
    List<Vehicule> rechercherParTarifSuperieurOuEgal(BigDecimal tarif);

    // Scénario 11
    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);

    // Scénario 12
    List<Vehicule> rechercherParCategorieSuvOuBerline();
    List<Vehicule> rechercherParCategories(CategorieVehicule cat1, CategorieVehicule cat2);

    // Scénario 13
    List<Vehicule> rechercherParMarqueEtTarifInferieur(String marque, BigDecimal tarif);

    // Scénario 17
    List<Vehicule> rechercherVehiculesDisponiblesTriesParTarifAsc();

    // Scénario 18
    List<Vehicule> recupererVehiculesTriesParTarifDesc();

    // Afficher les véhicules d'une agence donnée (JPQL @Query)
    List<Vehicule> getVehiculesByAgence(Long idAgence);

    // Compter le nombre de véhicules de chaque agence
    List<Object[]> countVehiculesByAgence();
}
