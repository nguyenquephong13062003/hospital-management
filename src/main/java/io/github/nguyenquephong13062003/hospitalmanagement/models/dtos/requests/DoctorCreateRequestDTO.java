package io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * Data Transfer Object (DTO) used to create a new Doctor.
 *
 * <p>
 * This DTO represents the request body received from clients when creating
 * a new doctor resource.
 * </p>
 *
 * <h2>Responsibilities</h2>
 *
 * <ul>
 *     <li>Receive client input for doctor creation.</li>
 *     <li>Apply request validation using Hibernate Validation.</li>
 *     <li>Remain independent of the persistence layer.</li>
 * </ul>
 *
 * <h2>Validation</h2>
 *
 * <p>
 * Validation constraints ensure that all required fields contain valid
 * values before the request reaches the Service layer.
 * </p>
 *
 * @author Nguyen Que Phong
 * @since 1.0.0
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorCreateRequestDTO {

    /**
     * Doctor's first name.
     *
     * <p>
     * Required and must not exceed 50 characters.
     * </p>
     */
    @NotBlank(message = "First name is required.")
    @Size(max = 50, message = "First name must not exceed 50 characters.")
    private String firstName;

    /**
     * Doctor's last name.
     *
     * <p>
     * Required and must not exceed 50 characters.
     * </p>
     */
    @NotBlank(message = "Last name is required.")
    @Size(max = 50, message = "Last name must not exceed 50 characters.")
    private String lastName;

    /**
     * Doctor's medical specialization.
     *
     * <p>
     * Required and must not exceed 100 characters.
     * </p>
     */
    @NotBlank(message = "Specialization is required.")
    @Size(max = 100, message = "Specialization must not exceed 100 characters.")
    private String specialization;

}
