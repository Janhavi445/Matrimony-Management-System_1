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
public class DistrictDTO {

   

    @NotNull(message = "State ID is required")
    private Long state_id;

    @NotBlank(message = "District name is required")
    @Size(min = 2, max = 50, message = "District name must be between 2 and 50 characters")
    private String name;

}