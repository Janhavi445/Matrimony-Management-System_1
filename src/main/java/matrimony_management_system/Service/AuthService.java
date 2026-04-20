package matrimony_management_system.Service;

import matrimony_management_system.DTO.LoginRequest;
import matrimony_management_system.Responce.LoginResponce;

public interface AuthService {

	LoginResponce customerLogin(LoginRequest loginRequest);
}