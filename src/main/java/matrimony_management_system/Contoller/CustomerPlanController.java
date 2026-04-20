package matrimony_management_system.Contoller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.CustomerPlanDTO;
import matrimony_management_system.Entity.Customer;
import matrimony_management_system.Entity.CustomerPlan;
import matrimony_management_system.Entity.Plan;
import matrimony_management_system.Service.CustomerPlanService;
import matrimony_management_system.Service.CustomerService;
import matrimony_management_system.Service.PlanService;

@RestController
@RequestMapping("/customerPlan")
public class CustomerPlanController {

    @Autowired
    private CustomerPlanService customerPlanService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private PlanService planService;

    @PostMapping("/saveCustomerPlan")
    public ResponseEntity<CustomerPlan> saveCustomerPlan(@Valid @RequestBody CustomerPlanDTO customerPlanDTO) {
        Customer customer = customerService.getCustomerById(customerPlanDTO.getCustomer_id().intValue());
        Plan plan = planService.getPlanById(customerPlanDTO.getPlan_id().intValue());
        if (customer == null || plan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        CustomerPlan customerPlan = new CustomerPlan();
        customerPlan.setCustomer_id(customer);
        customerPlan.setPlan_id(plan);
        customerPlan.setStart_date(LocalDate.parse(customerPlanDTO.getStart_date()));
        customerPlan.setExpiry_date(LocalDate.parse(customerPlanDTO.getExpiry_date()));
        customerPlan.setCreatedAt(LocalDateTime.now());
        customerPlan.setUpdatedAt(LocalDateTime.now());
        CustomerPlan saved = customerPlanService.saveCustomerPlan(customerPlan);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getCustomerPlan")
    public ResponseEntity<List<CustomerPlan>> getAllCustomerPlans() {
        List<CustomerPlan> customerPlans = customerPlanService.getAllCustomerPlans();
        if (customerPlans == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(customerPlans, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerPlan> getCustomerPlanById(@PathVariable("id") int id) {
        CustomerPlan customerPlan = customerPlanService.getCustomerPlanById(id);
        if (customerPlan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(customerPlan, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerPlan> updateCustomerPlan(@Valid @PathVariable("id") int id, @RequestBody CustomerPlanDTO customerPlanDTO) {
        CustomerPlan customerPlan = customerPlanService.getCustomerPlanById(id);
        if (customerPlan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Customer customer = customerService.getCustomerById(customerPlanDTO.getCustomer_id().intValue());
        Plan plan = planService.getPlanById(customerPlanDTO.getPlan_id().intValue());
        if (customer == null || plan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        customerPlan.setCustomer_id(customer);
        customerPlan.setPlan_id(plan);
        customerPlan.setStart_date(LocalDate.parse(customerPlanDTO.getStart_date()));
        customerPlan.setExpiry_date(LocalDate.parse(customerPlanDTO.getExpiry_date()));
        customerPlan.setCreatedAt(LocalDateTime.now());
        customerPlan.setUpdatedAt(LocalDateTime.now());
        CustomerPlan updated = customerPlanService.saveCustomerPlan(customerPlan);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerPlan(@PathVariable("id") int id) {
        CustomerPlan customerPlan = customerPlanService.getCustomerPlanById(id);
        if (customerPlan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        customerPlanService.deleteCustomerPlanById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}