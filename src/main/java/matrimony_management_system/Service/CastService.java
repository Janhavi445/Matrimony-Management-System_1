package matrimony_management_system.Service;

import java.util.List;


import matrimony_management_system.Entity.Caste;

public interface CastService {

	Caste saveCast(Caste caste);

	List<Caste> getAllCast();

	Caste getCastById(int id);

	void deleteById(int id);
}
