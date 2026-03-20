package in.sp.main.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

/**
 * DTO for creating/editing a product.
 */
@Data
public class ProductDTO {

    private Long id;

    @NotBlank(message = "Product name is required")
    private String name;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;

    private String description;

    @NotNull(message = "Category is required")
    private Long categoryId;

    private boolean featured;
    private boolean active = true;

    // Used for file upload
    private MultipartFile imageFile;
    private String existingImagePath;
}
