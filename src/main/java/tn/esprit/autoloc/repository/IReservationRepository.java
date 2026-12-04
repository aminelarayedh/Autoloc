package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // Partie V — N°14 : dateDebut postérieure à une date donnée
    List<Reservation> findByDateDebutAfter(LocalDate date);
}
