package matrimony_management_system.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.LoginRequest;
import matrimony_management_system.Entity.Customer;
import matrimony_management_system.Responce.LoginResponce;
import matrimony_management_system.Service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthContoller {
	
	@Autowired
	private AuthService authService;
	
	@GetMapping("/customer/login")
	public LoginResponce CustomerLogin(@Valid @RequestBody LoginRequest loginRequest) {
		
		return authService.customerLogin(loginRequest);
	}

}
