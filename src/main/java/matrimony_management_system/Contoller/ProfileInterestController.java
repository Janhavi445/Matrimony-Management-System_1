package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.ProfileInterestDTO;
import matrimony_management_system.Entity.Customer;
import matrimony_management_system.Entity.ProfileInterest;
import matrimony_management_system.Service.CustomerService;
import matrimony_management_system.Service.ProfileInterestService;

@RestController
@RequestMapping("/profileInterest")
public class ProfileInterestController {

    @Autowired
    private ProfileInterestService profileInterestService;

    @Autowired
    private CustomerService customerService;

    @PostMapping("/saveProfileInterest")
    public ResponseEntity<ProfileInterest> saveProfileInterest(@Valid @RequestBody ProfileInterestDTO dto) {
        Customer fromCustomer = customerService.getCustomerById(dto.getFrom_customer_id().intValue());
        Customer toCustomer = customerService.getCustomerById(dto.getTo_customer_id().intValue());
        if (fromCustomer == null || toCustomer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ProfileInterest profileInterest = new ProfileInterest();
        profileInterest.setFrom_customer_id(fromCustomer);
        profileInterest.setTo_customer_id(toCustomer);
        profileInterest.setStatus(dto.getStatus());
        ProfileInterest saved = profileInterestService.saveProfileInterest(profileInterest);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getProfileInterest")
    public ResponseEntity<List<ProfileInterest>> getAllProfileInterests() {
        List<ProfileInterest> interests = profileInterestService.getAllProfileInterests();
        if (interests == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(interests, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfileInterest> getProfileInterestById(@PathVariable("id") int id) {
        ProfileInterest interest = profileInterestService.getProfileInterestById(id);
        if (interest == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(interest, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfileInterest> updateProfileInterest(@Valid @PathVariable("id") int id, @RequestBody ProfileInterestDTO dto) {
        ProfileInterest interest = profileInterestService.getProfileInterestById(id);
        if (interest == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Customer fromCustomer = customerService.getCustomerById(dto.getFrom_customer_id().intValue());
        Customer toCustomer = customerService.getCustomerById(dto.getTo_customer_id().intValue());
        if (fromCustomer == null || toCustomer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        interest.setFrom_customer_id(fromCustomer);
        interest.setTo_customer_id(toCustomer);
        interest.setStatus(dto.getStatus());
        ProfileInterest updated = profileInterestService.saveProfileInterest(interest);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfileInterest(@PathVariable("id") int id) {
        ProfileInterest interest = profileInterestService.getProfileInterestById(id);
        if (interest == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        profileInterestService.deleteProfileInterestById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}