package matrimony_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import matrimony_management_system.Entity.Taluka;

@Repository
public interface TalukaRepo extends JpaRepository<Taluka, Integer> {

}
