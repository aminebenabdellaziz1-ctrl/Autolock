package tn.esprit.autolock.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolock.Repositories.ContratRepository;
import tn.esprit.autolock.entities.Contrat;
import tn.esprit.autolock.entities.Reservation;
import tn.esprit.autolock.Repositories.ReservationRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class ContratService implements IContratService{
    private ContratRepository contratRepo;
    private ReservationRepository reservationRepo;
    @Override
    public Contrat ajouterContrat(Contrat contrat) {
        return contratRepo.save(contrat);
    }

    @Override
    public Contrat modifierContrat(Contrat contrat) {
        return contratRepo.save(contrat);
    }

    @Override
    public void supprimerContrat(Long id) {
        contratRepo.deleteById(id);

    }

    @Override
    public List<Contrat> recupererContrats() {
        return contratRepo.findAll();
    }

    @Override
    public void affecterReservationAContrat(Long idContrat, Long idReservation) {

        Contrat contrat = contratRepo.findById(idContrat)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable"));

        Reservation reservation = reservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable"));

        contrat.setReservation(reservation);

        contratRepo.save(contrat);
    }

    @Override
    public void desaffecterReservationDuContrat(Long idContrat) {

        Contrat contrat = contratRepo.findById(idContrat)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable"));

        contrat.setReservation(null);

        contratRepo.save(contrat);
    }
}
