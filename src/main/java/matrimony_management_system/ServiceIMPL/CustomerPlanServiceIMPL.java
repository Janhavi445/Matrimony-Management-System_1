package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.CustomerPlan;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.CustomerPlanRepo;
import matrimony_management_system.Service.CustomerPlanService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerPlanServiceIMPL implements CustomerPlanService {
	
	@Autowired
	private CustomerPlanRepo customerPlanRepo;

	@Override
	public CustomerPlan saveCustomerPlan(CustomerPlan customerPlan) {
		try {
			return customerPlanRepo.save(customerPlan) ;
		} catch (Exception e) {
			throw new DataBaseException("Database Error...!");
		}
	
	}

	@Override
	public List<CustomerPlan> getAllCustomerPlans() {
		try {
			return customerPlanRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Customer Plan List Not Exist...!");
		}
		
	}

	@Override
	public CustomerPlan getCustomerPlanById(int id) {
		
		return customerPlanRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer Plan not Exist With this id "+id) );
	}

	@Override
	public void deleteCustomerPlanById(int id) {
		try {
			customerPlanRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("Customer Plan not Exist With this id "+id);
		}

	}

}
