package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Customer;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.CustomerRepo;
import matrimony_management_system.Service.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class customerServiceIMPL implements CustomerService {
	
	@Autowired
	private CustomerRepo customerRepo;

	@Override
	public Customer saveCustomer(Customer customer) {
		try {
		return customerRepo.save(customer);
		} catch (Exception e) {
		throw new DataBaseException("Database Error...!");
		}
		
	}

	@Override
	public List<Customer> getAllCustomers() {
		try {
			return customerRepo.findAll();
		} catch (Exception e) {
		 throw new ResourceNotFoundException("Customer List are not exist...!");	
		}
		
	}

	@Override
	public Customer getCustomerById(int id) {
		
		return customerRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer List Are not exist with this id"+id));
	}

	@Override
	public void deleteCustomerById(int id) {
		try {
			customerRepo.findById(id);
			customerRepo.deleteById(id);
			
		} catch (Exception e) {
			throw new ResourceNotFoundException("Customer Not exist for this id"+id);
		}

	}

}
