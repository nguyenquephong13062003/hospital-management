package io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Data Transfer Object (DTO) representing a Doctor in API responses.
 *
 * <p>
 * This DTO is returned to clients when requesting doctor information.
 * It exposes only the data intended for public consumption and prevents
 * direct exposure of the underlying entity.
 * </p>
 *
 * <h2>Usage</h2>
 *
 * <ul>
 *     <li>Returned by Doctor-related REST endpoints.</li>
 *     <li>Represents the response payload for doctor resources.</li>
 *     <li>Can be safely extended without affecting the persistence layer.</li>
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
public class DoctorResponseDTO {

    /**
     * Unique identifier of the doctor.
     */
    private Long id;

    /**
     * Doctor's first name.
     */
    private String firstName;

    /**
     * Doctor's last name.
     */
    private String lastName;

    /**
     * Medical specialization of the doctor.
     */
    private String specialization;

}
