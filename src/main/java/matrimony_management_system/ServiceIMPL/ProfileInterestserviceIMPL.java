package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.ProfileInterest;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.ProfileInterestRepo;
import matrimony_management_system.Service.ProfileInterestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileInterestserviceIMPL implements ProfileInterestService {
	
	@Autowired
	private ProfileInterestRepo interestRepo;

	@Override
	public ProfileInterest saveProfileInterest(ProfileInterest profileInterest) {
		try {
			return interestRepo.save(profileInterest);
		} catch (Exception e) {
			throw new DataBaseException("Database Error....!");
		}
	
	}

	@Override
	public List<ProfileInterest> getAllProfileInterests() {
		try {
			return interestRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Profile Interest list Not exist");
		}
		
	}

	@Override
	public ProfileInterest getProfileInterestById(int id) {
		
		return interestRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Profile Intereset Not Exist with this id"+id));
	}

	@Override
	public void deleteProfileInterestById(int id) {
		try {
			interestRepo.findById(id);
			interestRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("Profile Intereset not exist with this id:"+id);
		}

	}

}
