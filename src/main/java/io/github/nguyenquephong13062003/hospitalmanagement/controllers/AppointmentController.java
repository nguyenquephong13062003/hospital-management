package io.github.nguyenquephong13062003.hospitalmanagement.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses.AppointmentResponseDTO;
import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.wrappers.ApiResponse;

/**
 * REST controller for managing Appointment resources.
 *
 * <p>
 * This controller exposes RESTful endpoints for managing appointments
 * associated with a specific doctor using nested resources.
 * </p>
 *
 * <h2>Base URL</h2>
 *
 * <pre>
 * /api/v1/doctors/{doctorId}/appointments
 * </pre>
 *
 * <h2>REST API Convention</h2>
 *
 * <ul>
 *     <li>Appointments are nested under Doctor resources.</li>
 *     <li>Each appointment belongs to exactly one doctor.</li>
 *     <li>Use the doctor's identifier to access related appointments.</li>
 *     <li>All responses are wrapped inside {@link ApiResponse}.</li>
 * </ul>
 *
 * <h2>Supported Endpoints</h2>
 *
 * <pre>
 * GET /api/v1/doctors/{doctorId}/appointments
 * </pre>
 *
 * <h2>Responsibilities</h2>
 *
 * <ul>
 *     <li>Map HTTP requests.</li>
 *     <li>Validate request parameters.</li>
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
@RequestMapping("/api/v1/doctors/{doctorId}/appointments")
public class AppointmentController {

    /**
     * Retrieves all appointments belonging to the specified doctor.
     *
     * <p><b>HTTP Method:</b> GET</p>
     * <p><b>Endpoint:</b> /api/v1/doctors/{doctorId}/appointments</p>
     *
     * @param doctorId unique identifier of the doctor.
     * @return HTTP 200 containing all {@link AppointmentResponseDTO} of the specified doctor.
     *
     * @since 1.0.0
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<AppointmentResponseDTO>>> getAppointmentsByDoctor(
            @PathVariable Long doctorId
    ) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK.value(),
                        "Appointments retrieved successfully.",
                        List.of(),
                        "/api/v1/doctors/" + doctorId + "/appointments"
                )
        );
    }

}