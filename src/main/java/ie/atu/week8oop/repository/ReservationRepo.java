package ie.atu.week8oop.repository;

import ie.atu.week8oop.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepo  extends JpaRepository<Reservation, Long> {

}
