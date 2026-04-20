// CustomerProfileServiceImpl.java
package matrimony_management_system.ServiceIMPL;

import matrimony_management_system.Entity.CustomerProfile;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.CustomerProfileRepo;

import matrimony_management_system.Service.CustomerProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CustomerProfileServiceImpl implements CustomerProfileService {

    @Autowired
    private CustomerProfileRepo customerProfileRepository;

    @Override
    public CustomerProfile saveCustomerProfile(CustomerProfile customerProfile) {
        try {
        	return customerProfileRepository.save(customerProfile);
			
		} catch (Exception e) {
			throw new DataBaseException("Database Error...!");
		}
    }

    @Override
    public CustomerProfile getCustomerProfileById(int id) {
        return customerProfileRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("CustomerProfile not found with id: " + id));
    }

    @Override
    public List<CustomerProfile> getAllCustomerProfiles() {
        try {
        	return customerProfileRepository.findAll();
			
		} catch (Exception e) {
			throw new ResourceNotFoundException("Customer Profile not exist with this id ");
		}
    }

   
    @Override
    public void deleteCustomerProfileById(int id) {
        try {
        	customerProfileRepository.deleteById(id);
			
		} catch (Exception e) {
			throw new ResourceNotFoundException("CustomerProfile not found with id: " + id);
		}
    }


}
