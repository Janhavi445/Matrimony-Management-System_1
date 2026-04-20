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
public class StateDTO {

 

    @NotBlank(message = "State name is required")
    @Size(min = 2, max = 50, message = "State name must be between 2 and 50 characters")
    private String name;

}