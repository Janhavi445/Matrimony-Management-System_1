package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Plan;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.PlanRepo;
import matrimony_management_system.Service.PlanService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

@Service
public class PlanServiceIMPL implements PlanService {

	@Autowired
	private PlanRepo planRepo;
	@Override
	public Plan savePlan(Plan plan) {
		try {
			return planRepo.save(plan);
		} catch (Exception e) {
			throw new DataBaseException("Database Error...!");
		}
		
	}

	@Override
	public List<Plan> getAllPlans() {
		try {
			return planRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Plan Not exist");
		}
		
	}

	@Override
	public Plan getPlanById(int id) {
		
		return planRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Plan Not Exist with this id:"+id));
	}

	@Override
	public void deletePlanById(int id) {
		try {
			planRepo.findById(id);
			planRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("Plan not exist with this id:"+id);
		}

	}

}
