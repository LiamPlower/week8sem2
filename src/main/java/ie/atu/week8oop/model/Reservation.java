package ie.atu.week8oop.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservationID;

    @NotBlank(message = "equipmentTag is required")
    private String equipmentTag;

    @NotBlank(message = "studentEmail is required")
    @Email(message = "studentEmail must be a valid one")
    private String studentEmail;

    @NotNull(message = "reservationDate required")
    private LocalDate reservationDate;

    @Min(value = 0, message = "startHour must be between 1 and 23")
    @Max(value = 23, message = "startHour must be between 1 and 23")
    private int startHour;

    @Min(value = 1, message = "durationHour must be between 1 and 23")
    @Max(value = 24, message = "durationHour must be between 1 and 23")
    private int durationHour;

    public void add(Reservation reservation) {

    }

    public Object getReservationDate() {
        return null;
    }

    public int getDurationHours() {
        return 0;
    }

    public Long getReservationID() {
        return reservationID;
    }

    public void setReservationID(Long reservationID) {
        this.reservationID = reservationID;
    }

    public String getEquipmentTag() {
        return equipmentTag;
    }

    public void setEquipmentTag(String equipmentTag) {
        this.equipmentTag = equipmentTag;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public int getStartHour() {
        return startHour;
    }

    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    public int getDurationHour() {
        return durationHour;
    }

    public void setDurationHour(int durationHour) {
        this.durationHour = durationHour;
    }

    public Object getReservationsId() {
        return null;
    }
}
