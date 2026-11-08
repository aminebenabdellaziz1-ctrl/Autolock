package tn.esprit.autolock.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolock.Repositories.ClientRepository;
import tn.esprit.autolock.Repositories.ReservationRepository;
import tn.esprit.autolock.entities.Client;
import tn.esprit.autolock.entities.Reservation;

import java.util.List;

@AllArgsConstructor
@Service
public class ReservationService implements IReservationService {

    private ReservationRepository reservationRepo;
    private ClientRepository clientRepo;

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepo.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepo.save(reservation);
    }

    @Override
    public void supprimerReservation(Long id) {
        reservationRepo.deleteById(id);
    }

    @Override
    public List<Reservation> recupererReservations() {
        return reservationRepo.findAll();
    }

    @Override
    public void affecterClientAReservation(Long idReservation, Long idClient) {

        Reservation reservation = reservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable"));

        Client client = clientRepo.findById(idClient)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        reservation.setClient(client);

        reservationRepo.save(reservation);
    }

    @Override
    public void desaffecterClientDeReservation(Long idReservation) {

        Reservation reservation = reservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable"));

        reservation.setClient(null);

        reservationRepo.save(reservation);
    }


}