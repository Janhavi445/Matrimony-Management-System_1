package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.Consultancy;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.ConsultancyRepo;
import matrimony_management_system.Service.ConsultancyService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class consultancyServiceIMPL implements ConsultancyService {

	@Autowired
	public ConsultancyRepo consultancyRepo;
	@Override
	public Consultancy saveConsultancy(Consultancy consultancy) {
		// TODO Auto-generated method stub
		try {
			return consultancyRepo.save(consultancy);
		} catch (Exception e) {
			throw new DataBaseException("Database Connection Error....!");
		}
		
	}

	@Override
	public List<Consultancy> getAllConsultanc() {
		try {
			return consultancyRepo.findAll();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Consultancy List Not Exist....!");
		}
		
	}

	@Override
	public Consultancy getConsultancById(int id) {
		
		return consultancyRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Consultancy not exist with this id:"+id));
	}

	@Override
	public void deleteConsultancyById(int id) {
		try {
			consultancyRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceNotFoundException("Consultancy is not exist...!");
		}

	}

}
