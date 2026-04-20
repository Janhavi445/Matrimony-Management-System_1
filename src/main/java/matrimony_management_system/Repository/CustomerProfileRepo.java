package matrimony_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import matrimony_management_system.Entity.CustomerProfile;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerProfileRepo extends JpaRepository<CustomerProfile, Integer> {

}
