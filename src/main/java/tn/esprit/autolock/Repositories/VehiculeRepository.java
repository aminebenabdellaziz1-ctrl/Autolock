package tn.esprit.autolock.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autolock.entities.Vehicule;
import tn.esprit.autolock.entities.enumeration.CategorieVehicule;
import tn.esprit.autolock.entities.enumeration.StatutVehicule;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : Rechercher tous les véhicules ayant une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 2 : Rechercher tous les véhicules d'une catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3 : Rechercher les véhicules ayant un statut DISPONIBLE
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scénario 5 : Rechercher les véhicules dont la marque contient une chaîne saisie
    List<Vehicule> findByMarqueContaining(String marque);

    // Scénario 6 : Rechercher les véhicules dont le modèle commence par une chaîne saisie
    List<Vehicule> findByModeleStartingWith(String prefix);

    // Scénario 8 : Rechercher les véhicules dont le tarif est supérieur à un montant (ex: 100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 9 : Rechercher les véhicules dont le tarif est inférieur à un montant (ex: 50 DT)
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10 : Rechercher les véhicules dont le tarif est supérieur ou égal à un montant (ex: 80 DT)
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // Scénario 11 : Rechercher les véhicules d'une marque donnée ET ayant le statut DISPONIBLE
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 12 : Rechercher les véhicules appartenant à la catégorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule cat1, CategorieVehicule cat2);
    List<Vehicule> findByCategorieIn(Collection<CategorieVehicule> categories);

    // Scénario 13 : Rechercher les véhicules d'une marque donnée ET dont le tarif est inférieur à 100 DT
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // Scénario 17 : Afficher les véhicules disponibles classés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 18 : Afficher les véhicules classés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // Requête JPQL avec @Query : Afficher les véhicules appartenant à une agence donnée par son idAgence
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // Compter le nombre de véhicules de chaque agence
    @Query("SELECT v.agence, COUNT(v) FROM Vehicule v GROUP BY v.agence")
    List<Object[]> countVehiculesByAgence();
}

