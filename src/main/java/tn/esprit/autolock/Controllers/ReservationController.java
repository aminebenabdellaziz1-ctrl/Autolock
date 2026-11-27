package tn.esprit.autolock.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolock.entities.Reservation;
import tn.esprit.autolock.Services.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/Reservation")
@AllArgsConstructor
public class ReservationController {

    private IReservationService reservationService;

    @PostMapping("/AjouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @DeleteMapping("/supprimerReservation/{id}")
    public void supprimerReservation(@PathVariable Long id) {
        reservationService.supprimerReservation(id);
    }

    @GetMapping("/getReservations")
    public List<Reservation> afficherReservations() {
        return reservationService.recupererReservations();
    }

    @PutMapping("/affecterClient/{idReservation}/{idClient}")
    public void affecterClient(
            @PathVariable Long idReservation,
            @PathVariable Long idClient) {

        reservationService.affecterClientAReservation(idReservation, idClient);
    }

    @PutMapping("/desaffecterClient/{idReservation}")
    public void desaffecterClient(@PathVariable Long idReservation) {

        reservationService.desaffecterClientDeReservation(idReservation);
    }

    // Scénario 14 : Rechercher les réservations dont la date de début est postérieure à une date donnée
    @GetMapping("/recherche/date-debut-apres")
    public List<Reservation> rechercherParDateDebutApres(
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate date) {
        return reservationService.rechercherParDateDebutApres(date);
    }

    // Scénario 15 : Rechercher les réservations dont la date de fin est antérieure à une date donnée
    @GetMapping("/recherche/date-fin-avant")
    public List<Reservation> rechercherParDateFinAvant(
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate date) {
        return reservationService.rechercherParDateFinAvant(date);
    }

    // Afficher les réservations effectuées par un client
    @GetMapping("/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    // Compter le nombre de réservations effectuées par chaque client
    @GetMapping("/count-par-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

}