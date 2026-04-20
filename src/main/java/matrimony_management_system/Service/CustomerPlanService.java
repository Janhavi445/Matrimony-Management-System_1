package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.CustomerPlan;

public interface CustomerPlanService {

	CustomerPlan saveCustomerPlan(CustomerPlan customerPlan);

	List<CustomerPlan> getAllCustomerPlans();

	CustomerPlan getCustomerPlanById(int id);

	void deleteCustomerPlanById(int id);

}