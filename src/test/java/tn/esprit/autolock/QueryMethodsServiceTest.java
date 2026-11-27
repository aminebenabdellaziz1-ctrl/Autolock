package tn.esprit.autolock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolock.Repositories.AgenceRepository;
import tn.esprit.autolock.Repositories.MaintenanceRepository;
import tn.esprit.autolock.Repositories.ReservationRepository;
import tn.esprit.autolock.Repositories.VehiculeRepository;
import tn.esprit.autolock.Services.AgenceService;
import tn.esprit.autolock.Services.MaintenanceService;
import tn.esprit.autolock.Services.ReservationService;
import tn.esprit.autolock.Services.VehiculeService;
import tn.esprit.autolock.entities.Agence;
import tn.esprit.autolock.entities.Client;
import tn.esprit.autolock.entities.Maintenance;
import tn.esprit.autolock.entities.Reservation;
import tn.esprit.autolock.entities.Vehicule;
import tn.esprit.autolock.entities.enumeration.CategorieVehicule;
import tn.esprit.autolock.entities.enumeration.StatutVehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QueryMethodsServiceTest {

    @Mock
    private VehiculeRepository vehiculeRepo;

    @Mock
    private AgenceRepository agenceRepo;

    @Mock
    private ReservationRepository reservationRepo;

    @Mock
    private MaintenanceRepository maintenanceRepo;

    @InjectMocks
    private VehiculeService vehiculeService;

    @InjectMocks
    private AgenceService agenceService;

    @InjectMocks
    private ReservationService reservationService;

    @InjectMocks
    private MaintenanceService maintenanceService;

    private Vehicule v1;
    private Agence a1;
    private Reservation r1;
    private Maintenance m1;

    @BeforeEach
    void setUp() {
        v1 = new Vehicule();
        v1.setIdVehicule(1L);
        v1.setMarque("Toyota");
        v1.setModele("Corolla");
        v1.setCategorie(CategorieVehicule.BERLINE);
        v1.setTarifJournalier(new BigDecimal("120.00"));
        v1.setStatut(StatutVehicule.DISPONIBLE);

        a1 = new Agence();
        a1.setIdAgence(1L);
        a1.setNom("Agence Centrale Tunis");
        a1.setVille("Tunis");

        r1 = new Reservation();
        r1.setIdReservation(1L);
        r1.setDateDebut(LocalDate.of(2026, 12, 1));
        r1.setDateFin(LocalDate.of(2026, 12, 10));

        m1 = new Maintenance();
        m1.setIdMaintenance(1L);
        m1.setDateDebut(LocalDate.of(2026, 11, 1));
        m1.setDateFin(LocalDate.of(2026, 11, 15));
    }

    // Partie I
    @Test
    @DisplayName("Scénario 1 : Rechercher par marque")
    void testRechercherParMarque() {
        when(vehiculeRepo.findByMarque("Toyota")).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParMarque("Toyota");
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByMarque("Toyota");
    }

    @Test
    @DisplayName("Scénario 2 : Rechercher par catégorie")
    void testRechercherParCategorie() {
        when(vehiculeRepo.findByCategorie(CategorieVehicule.BERLINE)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParCategorie(CategorieVehicule.BERLINE);
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByCategorie(CategorieVehicule.BERLINE);
    }

    @Test
    @DisplayName("Scénario 3 : Rechercher par statut DISPONIBLE")
    void testRechercherVehiculesDisponibles() {
        when(vehiculeRepo.findByStatut(StatutVehicule.DISPONIBLE)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherVehiculesDisponibles();
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Test
    @DisplayName("Scénario 4 : Rechercher agences par ville")
    void testRechercherAgencesParVille() {
        when(agenceRepo.findByVille("Tunis")).thenReturn(List.of(a1));
        List<Agence> res = agenceService.rechercherParVille("Tunis");
        assertEquals(1, res.size());
        verify(agenceRepo).findByVille("Tunis");
    }

    // Partie II
    @Test
    @DisplayName("Scénario 5 : Rechercher marque contenant")
    void testRechercherParMarqueContient() {
        when(vehiculeRepo.findByMarqueContaining("oyo")).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParMarqueContient("oyo");
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByMarqueContaining("oyo");
    }

    @Test
    @DisplayName("Scénario 6 : Rechercher modèle commence par")
    void testRechercherParModeleCommencePar() {
        when(vehiculeRepo.findByModeleStartingWith("Cor")).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParModeleCommencePar("Cor");
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByModeleStartingWith("Cor");
    }

    @Test
    @DisplayName("Scénario 7 : Rechercher nom agence se terminant par")
    void testRechercherAgenceNomTerminePar() {
        when(agenceRepo.findByNomEndingWith("Tunis")).thenReturn(List.of(a1));
        List<Agence> res = agenceService.rechercherParNomSeTerminePar("Tunis");
        assertEquals(1, res.size());
        verify(agenceRepo).findByNomEndingWith("Tunis");
    }

    // Partie III
    @Test
    @DisplayName("Scénario 8 : Rechercher tarif > montant")
    void testRechercherParTarifSuperieur() {
        BigDecimal tarif = new BigDecimal("100");
        when(vehiculeRepo.findByTarifJournalierGreaterThan(tarif)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParTarifSuperieurA(tarif);
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByTarifJournalierGreaterThan(tarif);
    }

    @Test
    @DisplayName("Scénario 9 : Rechercher tarif < montant")
    void testRechercherParTarifInferieur() {
        BigDecimal tarif = new BigDecimal("50");
        when(vehiculeRepo.findByTarifJournalierLessThan(tarif)).thenReturn(List.of());
        List<Vehicule> res = vehiculeService.rechercherParTarifInferieurA(tarif);
        assertEquals(0, res.size());
        verify(vehiculeRepo).findByTarifJournalierLessThan(tarif);
    }

    @Test
    @DisplayName("Scénario 10 : Rechercher tarif >= montant")
    void testRechercherParTarifSuperieurOuEgal() {
        BigDecimal tarif = new BigDecimal("80");
        when(vehiculeRepo.findByTarifJournalierGreaterThanEqual(tarif)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParTarifSuperieurOuEgal(tarif);
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByTarifJournalierGreaterThanEqual(tarif);
    }

    // Partie IV
    @Test
    @DisplayName("Scénario 11 : Rechercher marque ET statut")
    void testRechercherParMarqueEtStatut() {
        when(vehiculeRepo.findByMarqueAndStatut("Toyota", StatutVehicule.DISPONIBLE)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParMarqueEtStatut("Toyota", StatutVehicule.DISPONIBLE);
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByMarqueAndStatut("Toyota", StatutVehicule.DISPONIBLE);
    }

    @Test
    @DisplayName("Scénario 12 : Rechercher SUV OU BERLINE")
    void testRechercherParCategorieSuvOuBerline() {
        when(vehiculeRepo.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherParCategorieSuvOuBerline();
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Test
    @DisplayName("Scénario 13 : Rechercher marque ET tarif < 100")
    void testRechercherParMarqueEtTarifInferieur() {
        BigDecimal tarif = new BigDecimal("100");
        when(vehiculeRepo.findByMarqueAndTarifJournalierLessThan("Toyota", tarif)).thenReturn(List.of());
        List<Vehicule> res = vehiculeService.rechercherParMarqueEtTarifInferieur("Toyota", tarif);
        assertEquals(0, res.size());
        verify(vehiculeRepo).findByMarqueAndTarifJournalierLessThan("Toyota", tarif);
    }

    // Partie V
    @Test
    @DisplayName("Scénario 14 : Réservation date début après")
    void testRechercherParDateDebutApres() {
        LocalDate d = LocalDate.of(2026, 11, 30);
        when(reservationRepo.findByDateDebutAfter(d)).thenReturn(List.of(r1));
        List<Reservation> res = reservationService.rechercherParDateDebutApres(d);
        assertEquals(1, res.size());
        verify(reservationRepo).findByDateDebutAfter(d);
    }

    @Test
    @DisplayName("Scénario 15 : Réservation date fin avant")
    void testRechercherParDateFinAvant() {
        LocalDate d = LocalDate.of(2026, 12, 31);
        when(reservationRepo.findByDateFinBefore(d)).thenReturn(List.of(r1));
        List<Reservation> res = reservationService.rechercherParDateFinAvant(d);
        assertEquals(1, res.size());
        verify(reservationRepo).findByDateFinBefore(d);
    }

    @Test
    @DisplayName("Scénario 16 : Maintenance date fin entre")
    void testRechercherMaintenanceDateFinEntre() {
        LocalDate d1 = LocalDate.of(2026, 11, 1);
        LocalDate d2 = LocalDate.of(2026, 11, 30);
        when(maintenanceRepo.findByDateFinBetween(d1, d2)).thenReturn(List.of(m1));
        List<Maintenance> res = maintenanceService.rechercherParDateFinEntre(d1, d2);
        assertEquals(1, res.size());
        verify(maintenanceRepo).findByDateFinBetween(d1, d2);
    }

    // Partie VI
    @Test
    @DisplayName("Scénario 17 : Véhicules disponibles triés par tarif croissant")
    void testRechercherVehiculesDisponiblesTriesParTarifAsc() {
        when(vehiculeRepo.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.rechercherVehiculesDisponiblesTriesParTarifAsc();
        assertEquals(1, res.size());
        verify(vehiculeRepo).findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Test
    @DisplayName("Scénario 18 : Véhicules triés par tarif décroissant")
    void testRecupererVehiculesTriesParTarifDesc() {
        when(vehiculeRepo.findAllByOrderByTarifJournalierDesc()).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.recupererVehiculesTriesParTarifDesc();
        assertEquals(1, res.size());
        verify(vehiculeRepo).findAllByOrderByTarifJournalierDesc();
    }

    @Test
    @DisplayName("JPQL @Query : Véhicules par idAgence")
    void testGetVehiculesByAgence() {
        when(vehiculeRepo.getVehiculesByAgence(1L)).thenReturn(List.of(v1));
        List<Vehicule> res = vehiculeService.getVehiculesByAgence(1L);
        assertEquals(1, res.size());
        verify(vehiculeRepo).getVehiculesByAgence(1L);
    }

    @Test
    @DisplayName("JPQL @Query : Réservations par idClient")
    void testGetReservationsByClient() {
        when(reservationRepo.getReservationsByClient(1L)).thenReturn(List.of(r1));
        List<Reservation> res = reservationService.getReservationsByClient(1L);
        assertEquals(1, res.size());
        verify(reservationRepo).getReservationsByClient(1L);
    }

    @Test
    @DisplayName("JPQL @Query : Compter véhicules par agence")
    void testCountVehiculesByAgence() {
        List<Object[]> mockResult = java.util.Collections.singletonList(new Object[]{a1, 5L});
        when(vehiculeRepo.countVehiculesByAgence()).thenReturn(mockResult);
        List<Object[]> res = vehiculeService.countVehiculesByAgence();
        assertEquals(1, res.size());
        verify(vehiculeRepo).countVehiculesByAgence();
    }

    @Test
    @DisplayName("JPQL @Query : Compter réservations par client")
    void testCountReservationsByClient() {
        Client c1 = new Client();
        c1.setIdClient(1L);
        List<Object[]> mockResult = java.util.Collections.singletonList(new Object[]{c1, 3L});
        when(reservationRepo.countReservationsByClient()).thenReturn(mockResult);
        List<Object[]> res = reservationService.countReservationsByClient();
        assertEquals(1, res.size());
        verify(reservationRepo).countReservationsByClient();
    }
}
