package tn.esprit.firstproject.service.interfaces;

import tn.esprit.firstproject.entities.Reservation;
import java.util.List;
import java.time.LocalDate;
public interface IReservationService {

    public List<Reservation> retrieveAllReservations();

    public Reservation retrieveReservation(Long reservationId);

    public Reservation addReservation(Reservation reservation);

    public void removeReservation(Long reservationId);

    public Reservation modifyReservation(Reservation reservation);
    List<Reservation> getReservationsByDateDebutAfter(LocalDate date);

    List<Reservation> getReservationsByDateFinBefore(LocalDate date);
}