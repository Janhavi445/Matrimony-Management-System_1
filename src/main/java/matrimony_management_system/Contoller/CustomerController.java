package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.CustomerDTO;
import matrimony_management_system.Entity.Consultancy;
import matrimony_management_system.Entity.Customer;
import matrimony_management_system.Entity.District;
import matrimony_management_system.Entity.Religion;
import matrimony_management_system.Entity.State;
import matrimony_management_system.Entity.Subcaste;
import matrimony_management_system.Entity.Taluka;
import matrimony_management_system.Entity.Village;
import matrimony_management_system.Service.ConsultancyService;
import matrimony_management_system.Service.CustomerService;
import matrimony_management_system.Service.DistrictService;
import matrimony_management_system.Service.ReligionService;
import matrimony_management_system.Service.StateService;
import matrimony_management_system.Service.SubcasteService;
import matrimony_management_system.Service.TalukaService;
import matrimony_management_system.Service.VillageService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private ConsultancyService consultancyService;
    
    @Autowired
    private StateService stateService;
    
    @Autowired
    private DistrictService districtService;
    
    @Autowired
    private TalukaService talukaService;
    
    @Autowired
    private SubcasteService subcasteService;
    
    @Autowired
    private VillageService villageService;
    
    @Autowired
    private ReligionService religionService;
    
    @PostMapping("/registration")
    public ResponseEntity<Customer> saveCustomer(@Valid @RequestBody CustomerDTO customerDTO) {
    	 State state = stateService.getStateById(customerDTO.getState_id());
         District district = districtService.getDistrictById(customerDTO.getDistrict_id());
         Taluka taluka = talukaService.getTalukaById(customerDTO.getTaluka_id());
         Subcaste subcaste = subcasteService.getSubcasteById(customerDTO.getSubcaste_id());
         Village village = villageService.getVillageById(customerDTO.getVillage_id());
         Religion religion = religionService.getReligionById(customerDTO.getReligion_id());
         
      
        Consultancy consultancy = consultancyService.getConsultancById(customerDTO.getConsultancy_id().intValue());
        if (consultancy == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Customer customer = new Customer();
        customer.setCustomerName(customerDTO.getCustomerName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhoneNo(customerDTO.getPhoneNo());
        customer.setConsultancy_id(consultancy);
        customer.setState_id(state);
        customer.setDistrict_id(district);
        customer.setTaluka_id(taluka);
        customer.setVillage_id(village);
        customer.setSubcaste_id(subcaste);
        customer.setReligion_id(religion);
        Customer saved = customerService.saveCustomer(customer);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getCustomer")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        if (customers == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(customers, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") int id) {
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@Valid @PathVariable("id") int id, @RequestBody CustomerDTO customerDTO) {
    
   	 State state = stateService.getStateById(customerDTO.getState_id());
     District district = districtService.getDistrictById(customerDTO.getDistrict_id());
     Taluka taluka = talukaService.getTalukaById(customerDTO.getTaluka_id());
     Subcaste subcaste = subcasteService.getSubcasteById(customerDTO.getSubcaste_id());
     Village village = villageService.getVillageById(customerDTO.getVillage_id());
     Religion religion = religionService.getReligionById(customerDTO.getReligion_id());
     
    	
    	Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Consultancy consultancy = consultancyService.getConsultancById(customerDTO.getConsultancy_id().intValue());
        if (consultancy == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        customer.setCustomerName(customerDTO.getCustomerName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhoneNo(customerDTO.getPhoneNo());
        customer.setConsultancy_id(consultancy);
        customer.setState_id(state);
        customer.setDistrict_id(district);
        customer.setTaluka_id(taluka);
        customer.setVillage_id(village);
        customer.setSubcaste_id(subcaste);
        customer.setReligion_id(religion);
        Customer updated = customerService.saveCustomer(customer);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable("id") int id) {
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        customerService.deleteCustomerById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}