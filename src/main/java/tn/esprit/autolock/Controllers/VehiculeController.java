package tn.esprit.autolock.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolock.entities.Vehicule;
import tn.esprit.autolock.entities.enumeration.CategorieVehicule;
import tn.esprit.autolock.entities.enumeration.StatutVehicule;
import tn.esprit.autolock.Services.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/Vehicule")
@AllArgsConstructor
public class VehiculeController {

    private IVehiculeService vehiculeService;

    @PostMapping("/AjouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/supprimerVehicule/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    @GetMapping("/getVehicules")
    public List<Vehicule> afficherVehicules() {
        return vehiculeService.recupererVehicules();
    }

    // Scénario 1 : Rechercher par marque
    @GetMapping("/recherche/marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scénario 2 : Rechercher par catégorie
    @GetMapping("/recherche/categorie")
    public List<Vehicule> rechercherParCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    // Scénario 3 : Rechercher les véhicules disponibles
    @GetMapping("/recherche/disponibles")
    public List<Vehicule> rechercherVehiculesDisponibles() {
        return vehiculeService.rechercherVehiculesDisponibles();
    }

    // Scénario 5 : Rechercher par marque contenant une chaîne
    @GetMapping("/recherche/marque-contient")
    public List<Vehicule> rechercherParMarqueContient(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueContient(marque);
    }

    // Scénario 6 : Rechercher par modèle commençant par une chaîne
    @GetMapping("/recherche/modele-commence")
    public List<Vehicule> rechercherParModeleCommencePar(@RequestParam String prefix) {
        return vehiculeService.rechercherParModeleCommencePar(prefix);
    }

    // Scénario 8 : Rechercher par tarif > montant (ex: 100 DT)
    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> rechercherParTarifSuperieurA(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.rechercherParTarifSuperieurA(tarif);
    }

    // Scénario 9 : Rechercher par tarif < montant (ex: 50 DT)
    @GetMapping("/recherche/tarif-inferieur")
    public List<Vehicule> rechercherParTarifInferieurA(@RequestParam(defaultValue = "50") BigDecimal tarif) {
        return vehiculeService.rechercherParTarifInferieurA(tarif);
    }

    // Scénario 10 : Rechercher par tarif >= montant (ex: 80 DT)
    @GetMapping("/recherche/tarif-superieur-egal")
    public List<Vehicule> rechercherParTarifSuperieurOuEgal(@RequestParam(defaultValue = "80") BigDecimal tarif) {
        return vehiculeService.rechercherParTarifSuperieurOuEgal(tarif);
    }

    // Scénario 11 : Rechercher par marque ET statut DISPONIBLE (ou statut au choix)
    @GetMapping("/recherche/marque-statut")
    public List<Vehicule> rechercherParMarqueEtStatut(
            @RequestParam String marque,
            @RequestParam(defaultValue = "DISPONIBLE") StatutVehicule statut) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, statut);
    }

    // Scénario 12 : Rechercher par catégorie SUV OU BERLINE
    @GetMapping("/recherche/categories-suv-ou-berline")
    public List<Vehicule> rechercherParCategorieSuvOuBerline() {
        return vehiculeService.rechercherParCategorieSuvOuBerline();
    }

    // Scénario 13 : Rechercher par marque ET tarif < montant (ex: 100 DT)
    @GetMapping("/recherche/marque-tarif-inferieur")
    public List<Vehicule> rechercherParMarqueEtTarifInferieur(
            @RequestParam String marque,
            @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.rechercherParMarqueEtTarifInferieur(marque, tarif);
    }

    // Scénario 17 : Véhicules disponibles triés par tarif croissant
    @GetMapping("/recherche/disponibles-tri-tarif-asc")
    public List<Vehicule> rechercherVehiculesDisponiblesTriesParTarifAsc() {
        return vehiculeService.rechercherVehiculesDisponiblesTriesParTarifAsc();
    }

    // Scénario 18 : Véhicules triés par tarif décroissant
    @GetMapping("/recherche/tri-tarif-desc")
    public List<Vehicule> recupererVehiculesTriesParTarifDesc() {
        return vehiculeService.recupererVehiculesTriesParTarifDesc();
    }

    // Afficher les véhicules appartenant à une agence donnée (JPQL @Query)
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    // Compter le nombre de véhicules de chaque agence
    @GetMapping("/count-par-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
