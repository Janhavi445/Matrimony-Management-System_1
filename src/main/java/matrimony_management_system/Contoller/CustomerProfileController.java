package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.CustomerProfileDTO;
import matrimony_management_system.Entity.*;
import matrimony_management_system.Service.*;

@RestController
@RequestMapping("/customerProfile")
public class CustomerProfileController {

    @Autowired
    private CustomerProfileService customerProfileService;
    

    @Autowired
    private CustomerService customerService;

    @Autowired
    private ReligionService religionService;

    @Autowired
    private CastService castService;

    @Autowired
    private SubcasteService subcasteService;

    @PostMapping("/saveCustomerProfile")
    public ResponseEntity<CustomerProfile> saveCustomerProfile(@Valid @RequestBody CustomerProfileDTO dto) {
        Customer customer = customerService.getCustomerById(dto.getCustomer_id().intValue());
        Religion religion = religionService.getReligionById(dto.getReligion_id().intValue());
        Caste caste = castService.getCastById(dto.getCasteId().intValue());
        Subcaste subcaste = subcasteService.getSubcasteById(dto.getSubcasteId().intValue());
        
        if (customer == null || religion == null || caste == null || subcaste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        CustomerProfile profile = new CustomerProfile();
        profile.setCustomer_id(customer);
        profile.setAge(dto.getAge());
        profile.setGender(dto.getGender());
        profile.setHeight(dto.getHeight());
        profile.setEducation(dto.getEducation());
        profile.setOccupation(dto.getOccupation());
        profile.setIncome(dto.getIncome());
        profile.setReligion_id(religion);
        profile.setCaste_id(caste);
        profile.setSubcaste_id(subcaste);
        
        CustomerProfile saved = customerProfileService.saveCustomerProfile(profile);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getCustomerProfile")
    public ResponseEntity<List<CustomerProfile>> getAllCustomerProfiles() {
        List<CustomerProfile> profiles = customerProfileService.getAllCustomerProfiles();
        if (profiles == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(profiles, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerProfile> getCustomerProfileById(@PathVariable("id") int id) {
        CustomerProfile profile = customerProfileService.getCustomerProfileById(id);
        if (profile == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(profile, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerProfile> updateCustomerProfile(@Valid @PathVariable("id") int id, @RequestBody CustomerProfileDTO dto) {
        CustomerProfile profile = customerProfileService.getCustomerProfileById(id);
        if (profile == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Customer customer = customerService.getCustomerById(dto.getCustomer_id().intValue());
        Religion religion = religionService.getReligionById(dto.getReligion_id().intValue());
        Caste caste = castService.getCastById(dto.getCasteId().intValue());
        Subcaste subcaste = subcasteService.getSubcasteById(dto.getSubcasteId().intValue());
        
        if (customer == null || religion == null || caste == null || subcaste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        profile.setCustomer_id(customer);
        profile.setAge(dto.getAge());
        profile.setGender(dto.getGender());
        profile.setHeight(dto.getHeight());
        profile.setEducation(dto.getEducation());
        profile.setOccupation(dto.getOccupation());
        profile.setIncome(dto.getIncome());
        profile.setReligion_id(religion);
        profile.setCaste_id(caste);
        profile.setSubcaste_id(subcaste);
        CustomerProfile updated = customerProfileService.saveCustomerProfile(profile);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerProfile(@PathVariable("id") int id) {
        CustomerProfile profile = customerProfileService.getCustomerProfileById(id);
        if (profile == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        customerProfileService.deleteCustomerProfileById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}