package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Religion;

public interface ReligionService {

	Religion saveReligion(Religion religion);

	List<Religion> getAllReligions();

	Religion getReligionById(int id);

	void deleteReligionById(int id);

}