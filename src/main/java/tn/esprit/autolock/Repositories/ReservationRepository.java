package tn.esprit.autolock.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autolock.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Scénario 14 : Rechercher les réservations dont la date de début est postérieure à une date donnée
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scénario 15 : Rechercher les réservations dont la date de fin est antérieure à une date donnée
    List<Reservation> findByDateFinBefore(LocalDate date);

    // Afficher les réservations effectuées par un client
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // Compter le nombre de réservations effectuées par chaque client
    @Query("SELECT r.client, COUNT(r) FROM Reservation r GROUP BY r.client")
    List<Object[]> countReservationsByClient();
}


