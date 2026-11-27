package tn.esprit.autolock.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolock.Repositories.AgenceRepository;
import tn.esprit.autolock.Repositories.VehiculeRepository;
import tn.esprit.autolock.entities.Agence;
import tn.esprit.autolock.entities.Vehicule;

import java.util.List;
@AllArgsConstructor
@Service
public class AgenceService implements IAgenceService{

    private AgenceRepository agenceRepo;
    private VehiculeRepository vehiculeRepo;

    @Override
    public Agence ajouterAgence(Agence agence) {

        return agenceRepo.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {

        return agenceRepo.save(agence);
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepo.deleteById(id);

    }

    @Override
    public List<Agence> recupererlAgences() {

        return agenceRepo.findAll();
    }
    // AFFECTATION
    @Override
    public void affecterVehiculeAAgence(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable"));

        vehicule.setAgence(agence);

        vehiculeRepo.save(vehicule);
    }

    // DESAFFECTATION
    @Override
    public void desaffecterVehiculeDAgence(Long idVehicule) {

        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        vehicule.setAgence(null);

        vehiculeRepo.save(vehicule);
    }

    // Scénario 4 : Rechercher les agences situées dans une ville donnée
    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepo.findByVille(ville);
    }

    // Scénario 7 : Rechercher les agences dont le nom se termine par une chaîne saisie
    @Override
    public List<Agence> rechercherParNomSeTerminePar(String suffix) {
        return agenceRepo.findByNomEndingWith(suffix);
    }
}



