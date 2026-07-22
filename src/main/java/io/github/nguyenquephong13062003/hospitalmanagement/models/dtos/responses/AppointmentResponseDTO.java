package io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) representing an Appointment in API responses.
 *
 * <p>
 * This DTO is returned to clients when requesting appointment information.
 * It contains only the data intended for public consumption and remains
 * independent of the persistence layer.
 * </p>
 *
 * <h2>Usage</h2>
 *
 * <ul>
 *     <li>Returned by Appointment-related REST endpoints.</li>
 *     <li>Represents appointment resources in API responses.</li>
 *     <li>Can be extended without affecting JPA entities.</li>
 * </ul>
 *
 * <h2>Design Principles</h2>
 *
 * <ul>
 *     <li>Contains only response data.</li>
 *     <li>Does not contain validation annotations.</li>
 *     <li>Independent of JPA entities.</li>
 *     <li>Uses Lombok to reduce boilerplate code.</li>
 * </ul>
 *
 * @author Nguyen Que Phong
 * @since 1.0.0
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentResponseDTO {

    /**
     * Unique identifier of the appointment.
     */
    private Long id;

    /**
     * Unique identifier of the doctor.
     */
    private Long doctorId;

    /**
     * Date and time of the appointment.
     */
    private LocalDateTime appointmentDateTime;

    /**
     * Current status of the appointment.
     */
    private String status;

}
