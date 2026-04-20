package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Customer;

public interface CustomerService {

	Customer saveCustomer(Customer customer);

	List<Customer> getAllCustomers();

	Customer getCustomerById(int id);

	void deleteCustomerById(int id);

}