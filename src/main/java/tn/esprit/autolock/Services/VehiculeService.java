package tn.esprit.autolock.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolock.Repositories.VehiculeRepository;
import tn.esprit.autolock.entities.Vehicule;
import tn.esprit.autolock.entities.enumeration.CategorieVehicule;
import tn.esprit.autolock.entities.enumeration.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {

    private VehiculeRepository vehiculeRepo;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepo.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepo.save(vehicule);
    }

    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepo.deleteById(id);
    }

    @Override
    public List<Vehicule> recupererVehicules() {
        return vehiculeRepo.findAll();
    }

    // Scénario 1 : Rechercher tous les véhicules ayant une marque précise
    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepo.findByMarque(marque);
    }

    // Scénario 2 : Rechercher tous les véhicules d'une catégorie donnée
    @Override
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepo.findByCategorie(categorie);
    }

    // Scénario 3 : Rechercher les véhicules ayant un statut DISPONIBLE (ou statut donné)
    @Override
    public List<Vehicule> rechercherParStatut(StatutVehicule statut) {
        return vehiculeRepo.findByStatut(statut);
    }

    @Override
    public List<Vehicule> rechercherVehiculesDisponibles() {
        return vehiculeRepo.findByStatut(StatutVehicule.DISPONIBLE);
    }

    // Scénario 5 : Rechercher les véhicules dont la marque contient une chaîne saisie
    @Override
    public List<Vehicule> rechercherParMarqueContient(String marque) {
        return vehiculeRepo.findByMarqueContaining(marque);
    }

    // Scénario 6 : Rechercher les véhicules dont le modèle commence par une chaîne saisie
    @Override
    public List<Vehicule> rechercherParModeleCommencePar(String prefix) {
        return vehiculeRepo.findByModeleStartingWith(prefix);
    }

    // Scénario 8 : Rechercher les véhicules dont le tarif est supérieur à 100 DT (ou montant donné)
    @Override
    public List<Vehicule> rechercherParTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierGreaterThan(tarif);
    }

    // Scénario 9 : Rechercher les véhicules dont le tarif est inférieur à 50 DT (ou montant donné)
    @Override
    public List<Vehicule> rechercherParTarifInferieurA(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierLessThan(tarif);
    }

    // Scénario 10 : Rechercher les véhicules dont le tarif est supérieur ou égal à 80 DT (ou montant donné)
    @Override
    public List<Vehicule> rechercherParTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // Scénario 11 : Rechercher les véhicules d'une marque donnée ET ayant le statut DISPONIBLE
    @Override
    public List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepo.findByMarqueAndStatut(marque, statut);
    }

    // Scénario 12 : Rechercher les véhicules appartenant à la catégorie SUV OU BERLINE
    @Override
    public List<Vehicule> rechercherParCategorieSuvOuBerline() {
        return vehiculeRepo.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> rechercherParCategories(CategorieVehicule cat1, CategorieVehicule cat2) {
        return vehiculeRepo.findByCategorieOrCategorie(cat1, cat2);
    }

    // Scénario 13 : Rechercher les véhicules d'une marque donnée ET dont le tarif est inférieur à 100 DT (ou montant donné)
    @Override
    public List<Vehicule> rechercherParMarqueEtTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepo.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    // Scénario 17 : Afficher les véhicules disponibles classés par tarif croissant
    @Override
    public List<Vehicule> rechercherVehiculesDisponiblesTriesParTarifAsc() {
        return vehiculeRepo.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    // Scénario 18 : Afficher les véhicules classés par tarif décroissant
    @Override
    public List<Vehicule> recupererVehiculesTriesParTarifDesc() {
        return vehiculeRepo.findAllByOrderByTarifJournalierDesc();
    }

    // Afficher les véhicules appartenant à une agence donnée (JPQL @Query)
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepo.getVehiculesByAgence(idAgence);
    }

    // Compter le nombre de véhicules de chaque agence
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepo.countVehiculesByAgence();
    }
}
