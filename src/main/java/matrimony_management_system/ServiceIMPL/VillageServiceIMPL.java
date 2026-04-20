package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Village;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.VillageRepo;
import matrimony_management_system.Service.VillageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VillageServiceIMPL implements VillageService {

	@Autowired
	private VillageRepo villageRepo;
	
	@Override
	public Village saveVillage(Village village) {
		try {
			return villageRepo.save(village);
			
		} catch (Exception e) {
		throw new DataBaseException("Database Error....!");
		}
	}

	@Override
	public List<Village> getAllVillages() {
		try {
			return villageRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Village list not exist...!");
		}
		
	}

	@Override
	public Village getVillageById(int id) {
		
		return villageRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("This Village are not exist with this id:"+id));
	}

	@Override
	public void deleteVillageById(int id) {
		try {
			villageRepo.findById(id);
			villageRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("This Village are not exist with this id:"+id);
		}
	}

}
