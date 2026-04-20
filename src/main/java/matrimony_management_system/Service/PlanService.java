package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Plan;

public interface PlanService {

	Plan savePlan(Plan plan);

	List<Plan> getAllPlans();

	Plan getPlanById(int id);

	void deletePlanById(int id);

}