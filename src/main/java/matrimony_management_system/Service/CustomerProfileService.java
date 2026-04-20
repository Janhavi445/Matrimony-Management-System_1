// CustomerProfileService.java
package matrimony_management_system.Service;

import matrimony_management_system.Entity.CustomerProfile;

import java.util.List;

public interface CustomerProfileService {

    CustomerProfile saveCustomerProfile(CustomerProfile customer);

    CustomerProfile getCustomerProfileById(int id);

    List<CustomerProfile> getAllCustomerProfiles();

  
    void deleteCustomerProfileById(int id);
}
