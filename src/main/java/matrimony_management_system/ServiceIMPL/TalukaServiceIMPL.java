package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Taluka;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.TalukaRepo;
import matrimony_management_system.Service.TalukaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TalukaServiceIMPL implements TalukaService {
	
	@Autowired
	private TalukaRepo talukaRepo;

	@Override
	public Taluka saveTaluka(Taluka taluka) {
		try {
			return talukaRepo.save(taluka);
		} catch (Exception e) {
			throw new DataBaseException("Database Error...!");
		}
		
	}

	@Override
	public List<Taluka> getAllTalukas() {
		try {
			return talukaRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Talika List not Exist");
			}
		
	}

	@Override
	public Taluka getTalukaById(int id) {
		
		return talukaRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("This Taluka not exist with this id:"+id));
	}

	@Override
	public void deleteTalukaById(int id) {
		try {
			
			talukaRepo.findById(id);
			talukaRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("This Taluka not exist with this id:"+id);
		}

	}

}
