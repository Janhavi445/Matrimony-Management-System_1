package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.District;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Repository.DistrictRepo;
import matrimony_management_system.Service.DistrictService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

@Service
public class DistrictServiceIMPL implements DistrictService {
	
	@Autowired
	private DistrictRepo districtRepo;

	@Override
	public District saveDistrict(District district) {
		try {
			return districtRepo.save(district);
		} catch (Exception e) {
			throw new DataBaseException("Database Error...!");
		}
	
	}

	@Override
	public List<District> getAllDistricts() {
		try {
			return districtRepo.findAll();
		} catch (Exception e) {
			throw new ResourceAccessException("Distric List Not exist...!");
		}
	}

	@Override
	public District getDistrictById(int id) {
		
		return districtRepo.findById(id).orElseThrow(()-> new ResourceAccessException("Distric not exist with this id"+id));
	}

	@Override
	public void deleteDistrictById(int id) {
		try {
			districtRepo.findById(id);
			districtRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceAccessException("Distric not exist with this id"+id);
		}

	}

}
