package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Religion;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.ReligionRepo;
import matrimony_management_system.Service.ReligionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReligionServiceIMPL implements ReligionService {

	@Autowired
	private ReligionRepo religionRepo;
	@Override
	public Religion saveReligion(Religion religion) {
		try {
			return religionRepo.save(religion);
		} catch (Exception e) {
			throw new DataBaseException("Database Error...!");
		}
		
	}

	@Override
	public List<Religion> getAllReligions() {
		try {
			return religionRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Religions List not exist...!");
		}
		
	}

	@Override
	public Religion getReligionById(int id) {
		
		return religionRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Religion List not exist with this id:"+id));
	}

	@Override
	public void deleteReligionById(int id) {
		try {
			religionRepo.findById(id);
			religionRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("Religion not exist by this id:"+id);
		}

	}

}
