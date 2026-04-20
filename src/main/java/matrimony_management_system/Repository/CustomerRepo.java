package matrimony_management_system.Repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import matrimony_management_system.Entity.Customer;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {

	Optional<Customer> findByEmail(String email);
}
