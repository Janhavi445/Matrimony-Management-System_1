package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Admin;

public interface AdminService {

	Admin save(Admin admin);
	
	List<Admin> getAllAdmin();
	
	Admin getById(int id);
	
	void deleteById(int id);
	
	
}
