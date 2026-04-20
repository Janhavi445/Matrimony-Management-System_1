package matrimony_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import matrimony_management_system.Entity.Consultancy;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsultancyRepo extends JpaRepository<Consultancy , Integer> {

}
