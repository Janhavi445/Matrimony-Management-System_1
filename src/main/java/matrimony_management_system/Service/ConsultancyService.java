package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Consultancy;

public interface ConsultancyService {

	Consultancy saveConsultancy(Consultancy consultancy);
	
	List<Consultancy> getAllConsultanc();
	
	Consultancy getConsultancById(int id);
	
	void deleteConsultancyById(int id);
	
}
