package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.District;

public interface DistrictService {

	District saveDistrict(District district);

	List<District> getAllDistricts();

	District getDistrictById(int id);

	void deleteDistrictById(int id);

}