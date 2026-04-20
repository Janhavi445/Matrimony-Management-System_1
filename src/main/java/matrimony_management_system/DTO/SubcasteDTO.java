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
public class SubcasteDTO {



    @NotNull(message = "Caste ID is required")
    private Long caste_id;

    @NotBlank(message = "Subcaste name is required")
    @Size(min = 2, max = 50, message = "Subcaste name must be between 2 and 50 characters")
    private String subcast_name;

}