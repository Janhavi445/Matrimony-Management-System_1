package matrimony_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import matrimony_management_system.Entity.Admin;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepo extends JpaRepository<Admin, Integer> {
	
	Boolean existsByEmail(String email);

}
