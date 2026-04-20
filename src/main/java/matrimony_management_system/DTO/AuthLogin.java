package matrimony_management_system.DTO;

import jakarta.validation.constraints.NotBlank;

public class AuthLogin {

	@NotBlank(message ="Email must Required...")
	private String email;
	@NotBlank(message = "Plzz Enter pasword....")
	private String password;
}
