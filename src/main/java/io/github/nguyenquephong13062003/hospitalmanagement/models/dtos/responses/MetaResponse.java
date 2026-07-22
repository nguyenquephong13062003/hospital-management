package io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Metadata returned with API responses.
 *
 * <p>
 * Contains additional information about the response,
 * such as pagination details.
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
public class MetaResponse {

    /**
     * Total number of records.
     */
    private long totalElements;

    /**
     * Current page number.
     */
    private int currentPage;

}