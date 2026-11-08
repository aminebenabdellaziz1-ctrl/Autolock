package tn.esprit.autolock.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolock.Repositories.EquipementRepository;
import tn.esprit.autolock.entities.Equipement;
import tn.esprit.autolock.entities.Vehicule;
import tn.esprit.autolock.Repositories.VehiculeRepository;


import java.util.List;

@AllArgsConstructor
@Service
public class EquipementService implements IEquipementService {

    private EquipementRepository equipementRepo;
    private VehiculeRepository vehiculeRepo;

    @Override
    public Equipement ajouterEquipement(Equipement equipement) {
        return equipementRepo.save(equipement);
    }

    @Override
    public Equipement modifierEquipement(Equipement equipement) {
        return equipementRepo.save(equipement);
    }

    @Override
    public void supprimerEquipement(Long id) {
        equipementRepo.deleteById(id);
    }

    @Override
    public List<Equipement> recupererEquipements() {
        return equipementRepo.findAll();
    }

    @Override
    public void affecterEquipementAVehicule(Long idEquipement, Long idVehicule) {

        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable"));

        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        vehicule.getEquipements().add(equipement);

        vehiculeRepo.save(vehicule);
    }

    @Override
    public void desaffecterEquipementDuVehicule(Long idEquipement, Long idVehicule) {

        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        vehicule.getEquipements().removeIf(
                e -> e.getIdEquipement().equals(idEquipement)
        );

        vehiculeRepo.save(vehicule);
    }
}