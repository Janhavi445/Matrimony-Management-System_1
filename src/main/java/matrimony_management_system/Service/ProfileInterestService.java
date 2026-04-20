package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.ProfileInterest;

public interface ProfileInterestService {

	ProfileInterest saveProfileInterest(ProfileInterest profileInterest);

	List<ProfileInterest> getAllProfileInterests();

	ProfileInterest getProfileInterestById(int id);

	void deleteProfileInterestById(int id);

}