package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Taluka;

public interface TalukaService {

	Taluka saveTaluka(Taluka taluka);

	List<Taluka> getAllTalukas();

	Taluka getTalukaById(int id);

	void deleteTalukaById(int id);

}