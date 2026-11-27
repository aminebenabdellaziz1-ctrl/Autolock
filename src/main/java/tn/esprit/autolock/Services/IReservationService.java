package tn.esprit.autolock.Services;

import tn.esprit.autolock.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation ajouterReservation(Reservation reservation);

    Reservation modifierReservation(Reservation reservation);

    void supprimerReservation(Long id);

    List<Reservation> recupererReservations();

    void affecterClientAReservation(Long idReservation, Long idClient);

    void desaffecterClientDeReservation(Long idReservation);

    // Scénario 14
    List<Reservation> rechercherParDateDebutApres(LocalDate date);

    // Scénario 15
    List<Reservation> rechercherParDateFinAvant(LocalDate date);

    // Afficher les réservations effectuées par un client
    List<Reservation> getReservationsByClient(Long idClient);

    // Compter le nombre de réservations effectuées par chaque client
    List<Object[]> countReservationsByClient();
}
