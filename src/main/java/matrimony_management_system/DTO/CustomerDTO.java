package matrimony_management_system.DTO;

import jakarta.validation.constraints.Email;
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
public class CustomerDTO {




    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String customerName;

    @NotNull(message = "Consultancy ID is required")
    private Long consultancy_id;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid email address")
    private String email;

    @NotNull(message = "Phone is required")
    @Size(min = 10, max = 15, message = "Phone must be between 10 and 15 digits")
    private Long phoneNo;
    
    @NotBlank(message = "password id required")
    private String password;
    
    @NotNull(message = "State id is required")
    private int state_id;
    
    @NotNull(message = "District id is required")
    private int district_id;
    
    @NotNull(message = "Taluka id is required")
    private int taluka_id;
    
    @NotNull(message = "Village id is required")
    private int village_id;
    
    @NotNull(message = "Subcast id is required")
    private int subcaste_id;
    
    @NotNull(message = "Religion id is required")
    private int religion_id;

	
}