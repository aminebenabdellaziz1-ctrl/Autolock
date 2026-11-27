package tn.esprit.autolock.Services;

import tn.esprit.autolock.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {

    Maintenance ajouterMaintenance(Maintenance maintenance);

    Maintenance modifierMaintenance(Maintenance maintenance);

    void supprimerMaintenance(Long id);

    List<Maintenance> recupererMaintenances();

    // Scénario 16
    List<Maintenance> rechercherParDateFinEntre(LocalDate dateDebut, LocalDate dateFin);
}
