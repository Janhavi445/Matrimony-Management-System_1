package matrimony_management_system.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerProfileDTO {

    private Long id;

    @NotNull(message = "Customer ID is required")
    private Long customer_id;
    
    @NotBlank(message = "First name is Required")
    private String first_name;
    
    @NotBlank(message = "Last name is Required")
    private String last_name;
    
    @NotBlank(message = "Bio is Required")
    private String bio;
    

    
    @NotNull(message = "Age is required")
    @Min(value = 1, message = "Age must be at least 1")
    @Max(value = 120, message = "Age must be at most 120")
    private Integer age;

    @NotBlank(message = "Gender is required")
    @Size(min = 1, max = 10, message = "Gender must be between 1 and 10 characters (e.g., Male, Female)")
    private String gender;

    @NotNull(message = "Religion ID is required")
    private Long religion_id;

    @NotNull(message = "Caste ID is required")
    private Long casteId;

    @NotNull(message = "Subcaste ID is required")
    private Long subcasteId;

    @NotBlank(message = "Height is required")
    @Size(min = 1, max = 10, message = "Height must be a valid format (e.g., 5ft 6in or 168cm)")
    private String height;

    @NotBlank(message = "Education is required")
    @Size(min = 2, max = 100, message = "Education must be between 2 and 100 characters")
    private String education;

    @NotBlank(message = "Occupation is required")
    @Size(min = 2, max = 100, message = "Occupation must be between 2 and 100 characters")
    private String occupation;

    @NotNull(message = "Income is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Income must be greater than 0")
    private Double income;

    @NotBlank(message = "Marital status is required")
    @Size(min = 2, max = 20, message = "Marital status must be between 2 and 20 characters (e.g., SINGLE, MARRIED)")
    private String maritalStatus;

    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 200, message = "Address must be between 5 and 200 characters")
    private String address;

    @NotNull(message = "State ID is required")
    private Long stateId;

    @NotNull(message = "District ID is required")
    private Long districtId;

    @NotNull(message = "Taluka ID is required")
    private Long talukaId;

    @NotNull(message = "Village ID is required")
    private Long villageId;
  
   

}