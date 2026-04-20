package matrimony_management_system.ServiceIMPL;

import java.util.List;


import matrimony_management_system.Entity.Admin;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.DublicateException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.AdminRepo;
import matrimony_management_system.Service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class adminServiceIMPL implements AdminService {

	@Autowired
	private AdminRepo adminRepo;
	@Override
	public Admin save(Admin admin) {
		if(adminRepo.existsByEmail(admin.getEmail())){
			
			throw new DublicateException("This Admin is already Exist with this Email....");
		}
		try {
			return adminRepo.save(admin);
		} catch (Exception e) {
			throw new DataBaseException("This Admin is already Exist with this Email....");
		}
	}

	@Override
	public List<Admin> getAllAdmin() {
		try {
			return adminRepo.findAll();
		} catch (Exception e) {
		throw new DataBaseException("Admin List not find....!")	;
		}
	}

	@Override
	public Admin getById(int id) {
		
		return adminRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("This Admin not Exist by this id:"+id));
	}

	@Override
	public void deleteById(int id) {
		try {
			adminRepo.deleteById(id);
		} catch (Exception e) {
		throw new ResourceNotFoundException("This Admin with this id in not exist....!");
		}
		
	}

	

}
