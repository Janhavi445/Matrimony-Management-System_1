package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.Subcaste;

public interface SubcasteService {

	Subcaste saveSubcaste(Subcaste subcaste);

	List<Subcaste> getAllSubcastes();

	Subcaste getSubcasteById(int id);

	void deleteSubcasteById(int id);

}