package matrimony_management_system.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfileInterestDTO {



    @NotNull(message = "From Customer ID is required")
    private Long from_customer_id;

    @NotNull(message = "To Customer ID is required")
    private Long to_customer_id;

    @NotBlank(message = "Status is required")
    @Size(min = 2, max = 20, message = "Status must be between 2 and 20 characters (e.g., PENDING, ACCEPTED, REJECTED)")
    private String status;

}