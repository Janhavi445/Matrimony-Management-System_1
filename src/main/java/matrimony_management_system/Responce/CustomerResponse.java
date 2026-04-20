package matrimony_management_system.Responce;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import matrimony_management_system.Entity.Admin;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {

	
	private String name;
	private String email;
	private String role;
	
}
