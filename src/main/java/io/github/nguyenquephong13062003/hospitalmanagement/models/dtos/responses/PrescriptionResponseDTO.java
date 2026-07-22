package io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Data Transfer Object (DTO) representing a Prescription in API responses.
 *
 * <p>
 * This DTO is returned to clients when requesting prescription information.
 * It contains only the data intended for public consumption and remains
 * independent of the persistence layer.
 * </p>
 *
 * <h2>Usage</h2>
 *
 * <ul>
 *     <li>Returned by Prescription-related REST endpoints.</li>
 *     <li>Represents prescription resources in API responses.</li>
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
public class PrescriptionResponseDTO {

    /**
     * Unique identifier of the prescription.
     */
    private Long id;

    /**
     * Unique identifier of the patient.
     */
    private Long patientId;

    /**
     * Name of the prescribed medicine.
     */
    private String medicine;

    /**
     * Prescribed quantity.
     */
    private Integer quantity;

}