package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation reservation);
    void deleteById(Long id);

    // Partie V
    List<Reservation> findByDateDebutAfter(LocalDate date);
}
