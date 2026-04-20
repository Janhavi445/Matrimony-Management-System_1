package matrimony_management_system.ServiceIMPL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import matrimony_management_system.DTO.LoginRequest;
import matrimony_management_system.Entity.Customer;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.CustomerRepo;
import matrimony_management_system.Responce.LoginResponce;
import matrimony_management_system.Service.AuthService;

@Service
public class AuthSeviceIMPL implements AuthService {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public LoginResponce customerLogin(LoginRequest loginRequest) {

        Customer customer = customerRepo.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Email not found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), customer.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        LoginResponce response = new LoginResponce();
        response.setEmail(loginRequest.getEmail());
        response.setMessage("Login Successfully.....!");

        return response;
    }
}
