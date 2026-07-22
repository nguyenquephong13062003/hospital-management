package io.github.nguyenquephong13062003.hospitalmanagement.models.dtos.wrappers;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Generic pagination wrapper for paged API responses.
 *
 * <p>
 * This class provides a standardized structure for returning paginated
 * collections from REST API endpoints. It encapsulates both the current
 * page data and the associated pagination metadata.
 * </p>
 *
 * <h2>Response Structure</h2>
 *
 * <ul>
 *     <li><b>items</b> - List of resources in the current page.</li>
 *     <li><b>page</b> - Current page number.</li>
 *     <li><b>size</b> - Number of items per page.</li>
 *     <li><b>totalItems</b> - Total number of available items.</li>
 *     <li><b>totalPages</b> - Total number of pages.</li>
 *     <li><b>isLast</b> - Indicates whether the current page is the last page.</li>
 * </ul>
 *
 * <h2>Usage</h2>
 *
 * <ul>
 *     <li>Used for endpoints returning paginated collections.</li>
 *     <li>Typically wrapped inside {@link ApiResponse}.</li>
 *     <li>Can be created directly from Spring Data {@code Page<T>}.</li>
 * </ul>
 *
 * @param <T> the type of items contained in the current page.
 *
 * @author Nguyen Que Phong
 * @since 1.0.0
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    /**
     * List of resources contained in the current page.
     */
    private List<T> items;

    /**
     * Current page number.
     */
    private Integer page;

    /**
     * Maximum number of items per page.
     */
    private Integer size;

    /**
     * Total number of available items.
     */
    private Long totalItems;

    /**
     * Total number of available pages.
     */
    private Integer totalPages;

    /**
     * Indicates whether the current page is the last page.
     */
    private Boolean isLast;

}
