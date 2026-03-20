package in.sp.main.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * DTO for submitting a home delivery order.
 */
@Data
public class OrderDTO {

    @NotBlank(message = "Your name is required")
    private String customerName;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit Indian mobile number")
    private String phoneNumber;

    @NotBlank(message = "Delivery address is required")
    private String address;

    @NotBlank(message = "Item name is required")
    private String itemName;

    // Optional image upload
    private MultipartFile itemImage;
}
