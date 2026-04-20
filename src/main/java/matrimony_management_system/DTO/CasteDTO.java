package matrimony_management_system.DTO;

import jakarta.validation.constraints.Min;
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
public class CasteDTO {



    @NotNull(message = "Religion ID is required")
    @Min(value = 1, message = "Religion ID must be a positive number")
    private Long religionId;

    @NotBlank(message = "Caste name is required")
    @Size(min = 2, max = 50, message = "Caste name must be between 2 and 50 characters")
    private String cast_name;

}