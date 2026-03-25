package ie.atu.week8oop.service;

import ie.atu.week8oop.exception.ReservationConflictException;
import ie.atu.week8oop.exception.ReservationNotFoundException;
import ie.atu.week8oop.model.Reservation;
import ie.atu.week8oop.repository.ReservationRepo;
import ie.atu.week8oop.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {

    private List<Reservation> reservations;
    private final ReservationRepo reservationRepository;

    public ReservationService(ReservationRepo reservationRepository) {
        this.reservationRepository = reservationRepository;
    }


    public Reservation addReservation(Reservation reservation) {

        reservations = reservationRepository.findAll();


        for (Reservation existing : reservations) {

            if (existing.getEquipmentTag().equals(reservation.getEquipmentTag()) &&
                    existing.getReservationDate().equals(reservation.getReservationDate())) {

                int existingStart = existing.getStartHour();
                int existingEnd = existingStart + existing.getDurationHours();

                int newStart = reservation.getStartHour();
                int newEnd = newStart + reservation.getDurationHour();

                if (existingStart < newEnd && newStart < existingEnd) {
                    throw new ReservationConflictException("Time slot already booked");
                }
            }
        }

        reservationRepository.save(reservation);
        return reservation;
    }

    public List<Reservation> getAllReservations() {

        return reservationRepository.findAll();
    }

    public Reservation getReservationById(Long Id) {
        return  reservationRepository.findById(Id).orElseThrow(() -> new ReservationNotFoundException("Reservation not found"));
    }
}
