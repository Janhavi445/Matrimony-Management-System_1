package matrimony_management_system.DTO;

import java.sql.Date;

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
public class CustomerPlanDTO {



    @NotNull(message = "Customer ID is required")
    private Long customer_id;

    @NotNull(message = "Plan ID is required")
    private Long plan_id;

    @NotBlank(message = "Start date is required")
    @Size(min = 8, max = 10, message = "Start date format must be like 'yyyy-MM-dd' (8–10 characters)")
    private String start_date;

    @NotBlank(message = "End date is required")
    @Size(min = 8, max = 10, message = "End date format must be like 'yyyy-MM-dd' (8–10 characters)")
    private String expiry_date;

    @NotBlank(message = "Status is required")
    @Size(min = 2, max = 20, message = "Status must be between 2 and 20 characters (e.g., ACTIVE, EXPIRED)")
    private String status;
   
}