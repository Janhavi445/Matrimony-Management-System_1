package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Village;

public interface VillageService {

	Village saveVillage(Village village);

	List<Village> getAllVillages();

	Village getVillageById(int id);

	void deleteVillageById(int id);

}