package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Subcaste;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.SubcasteRepo;
import matrimony_management_system.Service.SubcasteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubCastServiceIMPL implements SubcasteService {
	@Autowired
	private SubcasteRepo subcasteRepo;

	@Override
	public Subcaste saveSubcaste(Subcaste subcaste) {
		
		try {
			return subcasteRepo.save(subcaste);
		} catch (Exception e) {
			throw new DataBaseException("Database Error...!");
		}
	}

	@Override
	public List<Subcaste> getAllSubcastes() {
		try {
			return subcasteRepo.findAll();
		} catch (Exception e) {
		throw new ResourceNotFoundException("Sub Cast List is not Exist...!");
		}
		
	}

	@Override
	public Subcaste getSubcasteById(int id) {
		
		return subcasteRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Sub Cast not exist by this id:"+id));
	}

	@Override
	public void deleteSubcasteById(int id) {
		try {
			subcasteRepo.findById(id);
			subcasteRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("Sub cast not exist with this id:"+id);
		}

	}

}
