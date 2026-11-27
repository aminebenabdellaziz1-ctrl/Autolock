package tn.esprit.autolock.Services;

import tn.esprit.autolock.entities.Agence;

import java.util.List;

public interface IAgenceService {

    Agence ajouterAgence(Agence agence);

    Agence modifierAgence(Agence agence);

    void supprimerAgence(Long id);

    List<Agence> recupererlAgences();
    void affecterVehiculeAAgence(Long idVehicule, Long idAgence);

    void desaffecterVehiculeDAgence(Long idVehicule);

    // Scénario 4
    List<Agence> rechercherParVille(String ville);

    // Scénario 7
    List<Agence> rechercherParNomSeTerminePar(String suffix);
}
