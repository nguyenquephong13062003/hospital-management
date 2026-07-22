package io.github.nguyenquephong13062003.hospitalmanagement.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses.PrescriptionResponseDTO;
import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.wrappers.ApiResponse;

/**
 * REST controller for managing Prescription resources.
 *
 * <p>
 * This controller exposes RESTful endpoints for managing prescriptions
 * associated with a specific patient using nested resources.
 * </p>
 *
 * <h2>Base URL</h2>
 *
 * <pre>
 * /api/v1/patients/{patientId}/prescriptions
 * </pre>
 *
 * <h2>REST API Convention</h2>
 *
 * <ul>
 *     <li>Prescriptions are nested under Patient resources.</li>
 *     <li>Each prescription belongs to exactly one patient.</li>
 *     <li>Use the patient's identifier to access related prescriptions.</li>
 *     <li>All responses are wrapped inside {@link ApiResponse}.</li>
 * </ul>
 *
 * <h2>Supported Endpoints</h2>
 *
 * <pre>
 * GET  /api/v1/patients/{patientId}/prescriptions/{prescriptionId}
 * POST /api/v1/patients/{patientId}/prescriptions
 * </pre>
 *
 * <h2>Responsibilities</h2>
 *
 * <ul>
 *     <li>Map HTTP requests.</li>
 *     <li>Validate request data.</li>
 *     <li>Delegate business logic to the Service layer.</li>
 *     <li>Return standardized API responses.</li>
 * </ul>
 *
 * <p>
 * Business logic should never be implemented inside this controller.
 * </p>
 *
 * @author Nguyen Que Phong
 * @since 2.0.0
 */
@RestController
@RequestMapping("/api/v1/patients/{patientId}/prescriptions")
public class PrescriptionController {

    /**
     * Retrieves a prescription belonging to the specified patient.
     *
     * <p><b>HTTP Method:</b> GET</p>
     * <p><b>Endpoint:</b> /api/v1/patients/{patientId}/prescriptions/{prescriptionId}</p>
     *
     * @param patientId unique identifier of the patient.
     * @param prescriptionId unique identifier of the prescription.
     * @return HTTP 200 containing the requested {@link PrescriptionResponseDTO}.
     * 
     * @see #createPrescription(Long)
     *
     * @since 1.0.0
     */
    @GetMapping("/{prescriptionId}")
    public ResponseEntity<ApiResponse<PrescriptionResponseDTO>> getPrescription(
            @PathVariable Long patientId,
            @PathVariable Long prescriptionId
    ) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK.value(),
                        "Prescription retrieved successfully.",
                        null,
                        "/api/v1/patients/" + patientId + "/prescriptions/" + prescriptionId
                )
        );
    }

    /**
     * Creates a new prescription for the specified patient.
     *
     * <p><b>HTTP Method:</b> POST</p>
     * <p><b>Endpoint:</b> /api/v1/patients/{patientId}/prescriptions</p>
     *
     * <p>
     * Request body validation will be introduced in a later exercise.
     * </p>
     *
     * @param patientId unique identifier of the patient.
     * @return HTTP 201 containing the created {@link PrescriptionResponseDTO}.
     * 
     * @see #getPrescription(Long, Long)
     *
     * @since 1.0.0
     */
    @PostMapping
    public ResponseEntity<ApiResponse<PrescriptionResponseDTO>> createPrescription(
            @PathVariable Long patientId
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                HttpStatus.CREATED.value(),
                                "Prescription created successfully.",
                                null,
                                "/api/v1/patients/" + patientId + "/prescriptions"
                        )
                );
    }

}