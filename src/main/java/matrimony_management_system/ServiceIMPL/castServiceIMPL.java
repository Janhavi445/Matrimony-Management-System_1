package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Caste;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.CastRepo;
import matrimony_management_system.Service.CastService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class castServiceIMPL implements CastService {
	
	@Autowired
	private CastRepo castRepo;

	@Override
	public Caste saveCast(Caste caste) {
		try {
			return castRepo.save(caste);
		} catch (Exception e) {
			throw new DataBaseException("Database Error...");
		}
		
	}

	@Override
	public List<Caste> getAllCast() {
		try {
			return castRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Cast List is not exist...!");
		}
	
	}

	@Override
	public Caste getCastById(int id) {
		
		return castRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Cast id is not exist...!"+id));
	}

	@Override
	public void deleteById(int id) {
		try {
			castRepo.deleteById(id);
			
		} catch (Exception e) {
			throw new ResourceNotFoundException("This cast is not exist.....!");
		}
	}

}
