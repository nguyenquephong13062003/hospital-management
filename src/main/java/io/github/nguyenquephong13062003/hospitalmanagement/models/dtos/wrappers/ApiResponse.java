package io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.wrappers;

import lombok.*;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses.MetaResponse;
import io.github.nguyenquephong13062003.hospitalmanagement.models.enums.ResponseStatus;


/**
 * Generic wrapper for all REST API responses.
 *
 * <p>
 * This class provides a standardized response structure for every API endpoint
 * in the application. Both successful and failed responses should use this
 * wrapper to ensure consistency across the system.
 * </p>
 *
 * <h2>Response Structure</h2>
 *
 * <ul>
 *     <li><b>success</b> - Indicates whether the request was processed successfully.</li>
 *     <li><b>status</b> - HTTP status code returned by the server.</li>
 *     <li><b>message</b> - Human-readable description of the response.</li>
 *     <li><b>data</b> - Response payload of the requested resource.</li>
 *     <li><b>timestamp</b> - Time when the response was generated.</li>
 *     <li><b>path</b> - Requested API endpoint.</li>
 * </ul>
 *
 * <h2>Design Principles</h2>
 *
 * <ul>
 *     <li>Provides a consistent response format for all endpoints.</li>
 *     <li>Supports any response payload through Java Generics.</li>
 *     <li>Can be extended to include pagination, validation errors,
 *     or custom error codes without changing controller signatures.</li>
 * </ul>
 *
 * @param <T> the type of the response payload.
 *
 * @author Nguyen Que Phong
 * @since 2.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    /**
     * Response status.
     */
    private ResponseStatus status;

    /**
     * HTTP status code of the response.
     */
    private int code;

    /**
     * Human-readable message describing the response.
     */
    private String message;

    /**
     * Response payload returned to the client.
     */
    private T data;

    /**
     * Timestamp indicating when the response was generated.
     *
     * <p>
     * Defaults to the current UTC time.
     * </p>
     */
    @Builder.Default
    private Instant timestamp = Instant.now();

    /**
     * API endpoint that handled the request.
     */
    private String path;

    /**
     * Additional response metadata.
     */
    private MetaResponse meta;

    /**
     * Creates a successful API response.
     *
     * <p>
     * This factory method builds a standardized success response with the
     * specified HTTP status, message, response payload, and request path.
     * </p>
     *
     * @param code  HTTP status code.
     * @param message success message.
     * @param data    response payload.
     * @param path    requested API endpoint.
     * @param <T>     response payload type.
     * @return a populated {@code ApiResponse} representing a successful request.
     *
     * @since 1.0.0
     */
    public static <T> ApiResponse<T> success(
            int code,
            String message,
            T data,
            String path
    ) {
        return ApiResponse.<T>builder()
                .status(ResponseStatus.SUCCESS)
                .code(code)
                .message(message)
                .data(data)
                .path(path)
                .build();
    }

    /**
     * Creates a successful API response for page.
     *
     * <p>
     * This factory method builds a success response for page with the
     * specified HTTP status, message, response payload, request path, and meta.
     * </p>
     *
     * @param code  HTTP status code.
     * @param message success message.
     * @param data    response payload.
     * @param path    requested API endpoint.
     * @param <T>     response payload type.
     * @param meta    requested API metadata.
     * @return a populated {@code ApiResponse} representing a successful request.
     *
     * @since 1.0.0
     */
    public static <T> ApiResponse<T> success(
            int code,
            String message,
            T data,
            String path,
            MetaResponse meta
    ) {
        return ApiResponse.<T>builder()
                .status(ResponseStatus.SUCCESS)
                .code(code)
                .message(message)
                .data(data)
                .path(path)
                .meta(meta)
                .build();
    }


}