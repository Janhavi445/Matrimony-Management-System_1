package matrimony_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import matrimony_management_system.Entity.Caste;
import org.springframework.stereotype.Repository;

@Repository
public interface CastRepo extends JpaRepository<Caste, Integer> {

}
