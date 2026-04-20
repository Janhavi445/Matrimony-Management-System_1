package matrimony_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import matrimony_management_system.Entity.CustomerPlan;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerPlanRepo extends JpaRepository<CustomerPlan, Integer> {

}
