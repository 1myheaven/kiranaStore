package in.sp.main.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * DTO for creating/editing an offer.
 */
@Data
public class OfferDTO {

    private Long id;

    @NotNull(message = "Product is required")
    private Long productId;

    @NotNull(message = "Discount percentage is required")
    @Min(value = 1, message = "Discount must be at least 1%")
    @Max(value = 99, message = "Discount cannot exceed 99%")
    private Integer discountPercentage;

    @NotNull(message = "Valid from date is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate validFrom;

    @NotNull(message = "Valid until date is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate validUntil;

    private String description;
    private boolean active = true;
}
