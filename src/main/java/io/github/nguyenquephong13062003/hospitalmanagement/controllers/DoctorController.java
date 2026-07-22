package io.github.nguyenquephong13062003.hospitalmanagement.controllers;

import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.requests.DoctorCreateRequestDTO;
import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.requests.DoctorUpdateRequestDTO;
import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses.DoctorResponseDTO;
import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses.MetaResponse;
import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.wrappers.ApiResponse;
import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.wrappers.PageResponse;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing Doctor resources.
 *
 * <p>
 * This controller exposes RESTful endpoints for performing CRUD operations
 * on {@code Doctor} resources.
 * </p>
 *
 * <h2>Base URL</h2>
 *
 * <pre>
 * /api/v1/doctors
 * </pre>
 *
 * <h2>REST API Convention</h2>
 *
 * <ul>
 *     <li>Use plural nouns for resource names.</li>
 *     <li>Use HTTP methods to represent operations.</li>
 *     <li>Do not use verbs in endpoint URLs.</li>
 *     <li>Use path variables to identify a single resource.</li>
 *     <li>All responses are wrapped inside {@link ApiResponse}.</li>
 * </ul>
 *
 * <h2>Supported Endpoints</h2>
 *
 * <pre>
 * GET    /api/v1/doctors
 * GET    /api/v1/doctors/{id}
 * POST   /api/v1/doctors
 * PUT    /api/v1/doctors/{id}
 * DELETE /api/v1/doctors/{id}
 * </pre>
 *
 * <h2>Responsibilities</h2>
 *
 * <ul>
 *     <li>Map HTTP requests.</li>
 *     <li>Validate request data (starting from Exercise 2).</li>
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
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    /**
     * Retrieves all doctors.
     *
     * <p><b>HTTP Method:</b> GET</p>
     * <p><b>Endpoint:</b> /api/v1/doctors</p>
     *
     * <p>
     * Returns all available doctors.
     * Pagination and filtering may be added in future exercises.
     * </p>
     *
     * @return HTTP 200 containing a page of {@link DoctorResponseDTO}.
     *
     * @see #getDoctorById(Long)
     * @see #createDoctor(DoctorCreateRequestDTO)
     *
     * @since 1.0.0
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<DoctorResponseDTO>>> getPagedDoctors() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Successfully retrieved the page of doctors.",
                        PageResponse.<DoctorResponseDTO>builder()
                                .items(List.of(
                                        DoctorResponseDTO.builder()
                                                .id(1L)
                                                .firstName("John")
                                                .lastName("Smith")
                                                .specialization("Cardiology")
                                                .build()
                                ))
                                .page(1)
                                .size(10)
                                .totalItems(1L)
                                .totalPages(1)
                                .isLast(true)
                                .build(),
                        "/api/v1/doctors",
                        MetaResponse.builder()
                                .totalElements(1)
                                .currentPage(1)
                                .build()
                )
        );
    }

    /**
     * Retrieves a doctor by its unique identifier.
     *
     * <p><b>HTTP Method:</b> GET</p>
     * <p><b>Endpoint:</b> /api/v1/doctors/{id}</p>
     *
     * @param id unique identifier of the doctor.
     * @return HTTP 200 containing the requested {@link DoctorResponseDTO}.
     *
     * @see #getAllDoctors()
     *
     * @since 1.0.0
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponseDTO>> getDoctorById(
            @PathVariable Long id
    ) {

        DoctorResponseDTO doctor = DoctorResponseDTO.builder()
                .id(id)
                .firstName("John")
                .lastName("Smith")
                .specialization("Cardiology")
                .build();

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Successfully retrieves a doctor by its unique identifier.",
                        doctor,
                        "/api/v1/doctors/{id}"
                )
        );
    }

    /**
     * Creates a new doctor.
     *
     * <p><b>HTTP Method:</b> POST</p>
     * <p><b>Endpoint:</b> /api/v1/doctors</p>
     *
     * <p>
     * Creates a new doctor from the supplied request body.
     * The request payload is validated using Hibernate Validation
     * before being processed by the Service layer.
     * </p>
     *
     * @param request request body containing doctor information.
     * @return HTTP 201 containing the created doctor.
     *
     * @see #updateDoctor(Long,DoctorUpdateRequestDTO)
     *
     * @since 2.0.0
     */
    @PostMapping
    public ResponseEntity<ApiResponse<DoctorResponseDTO>> createDoctor(
            @Valid @RequestBody DoctorCreateRequestDTO request
    ) {

        DoctorResponseDTO doctor = DoctorResponseDTO.builder()
                .id(1L)
                .firstName("John")
                .lastName("Smith")
                .specialization("Cardiology")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                201,
                                "Successfully created a new doctor.",
                                doctor,
                                "/api/v1/doctors"
                        )
                );
    }

    /**
     * Updates an existing doctor.
     *
     * <p><b>HTTP Method:</b> PUT</p>
     * <p><b>Endpoint:</b> /api/v1/doctors/{id}</p>
     *
     * <p>
     * Updates the doctor identified by the supplied identifier.
     * The request body is validated before processing.
     * </p>
     *
     * @param id unique doctor identifier.
     * @param request updated doctor information.
     * @return HTTP 200 containing the updated {@link DoctorResponseDTO}.
     *
     * @see #createDoctor(DoctorCreateRequestDTO)
     *
     * @since 2.0.0
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponseDTO>> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorUpdateRequestDTO request
    ) {

        DoctorResponseDTO doctor = DoctorResponseDTO.builder()
                .id(id)
                .firstName("Updated")
                .lastName("Doctor")
                .specialization("Neurology")
                .build();

        return ResponseEntity.ok(
                ApiResponse.success(
                        200,
                        "Successfully updated an existing doctor.",
                        doctor,
                        "/api/v1/doctors/{id}"
                )
        );
    }

    /**
     * Deletes a doctor by its unique identifier.
     *
     * <p><b>HTTP Method:</b> DELETE</p>
     * <p><b>Endpoint:</b> /api/v1/doctors/{id}</p>
     *
     * @param id unique identifier of the doctor.
     * @return HTTP 204 indicating the resource has been deleted.
     *
     * @see #getDoctorById(Long)
     *
     * @since 1.0.0
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDoctor(
            @PathVariable Long id
    ) {

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(
                        ApiResponse.success(
                                204,
                                "Successfully deleted a doctor by its unique identifier.",
                                null,
                                "/api/v1/doctors/{id}"
                        )
                );
    }

}