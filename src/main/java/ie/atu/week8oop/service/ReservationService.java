package ie.atu.week8oop.service;

import ie.atu.week8oop.exception.ReservationConflictException;
import ie.atu.week8oop.exception.ReservationNotFoundException;
import ie.atu.week8oop.model.Reservation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {

    private List<Reservation> reservations = new ArrayList<>();
    private long nextId = 1;

    public Reservation addReservation(Reservation reservation) {

        reservation.setReservationID(nextId++);



        for (Reservation existing : reservations) {

            if (existing.getEquipmentTag().equals(reservation.getEquipmentTag()) &&
                    existing.getReservationDate().equals(reservation.getReservationDate())) {

                int existingStart = existing.getStartHour();
                int existingEnd = existingStart + existing.getDurationHours();

                int newStart = reservation.getStartHour();
                int newEnd = newStart + reservation.getDurationHour();

                if (existingStart < newEnd && newStart < existingEnd) {
                    reservation.setReservationID(nextId--);
                    throw new ReservationConflictException("Time slot already booked");
                }
            }
        }
        reservations.add(reservation);
        return reservation;
    }

    public List<Reservation> getAllReservations() {
        return reservations;
    }

    public Reservation getReservationById(Long Id) {
        for (Reservation reservation : reservations) {
            Object id = null;
            if (reservation.getReservationsId().equals(id)) {
                return reservation;
            }
        }
        throw new ReservationNotFoundException("Reservation not found");
    }
}
