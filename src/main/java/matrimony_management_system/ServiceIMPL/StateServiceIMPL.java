package matrimony_management_system.ServiceIMPL;

import java.util.List;

import matrimony_management_system.Entity.State;
import matrimony_management_system.Exception.DataBaseException;
import matrimony_management_system.Exception.ResourceNotFoundException;
import matrimony_management_system.Repository.StatesRepo;
import matrimony_management_system.Service.StateService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

@Service
public class StateServiceIMPL implements StateService {
	
	@Autowired
	private StatesRepo statesRepo;

	@Override
	public State saveState(State state) {
		try {
			return statesRepo.save(state);
		} catch (Exception e) {
			throw new DataBaseException("Database Error....!");
			}
		
	}

	@Override
	public List<State> getAllStates() {
	try {
		return statesRepo.findAll();
		
	} catch (Exception e) {
		throw new ResourceNotFoundException("State List Not exist...!");
	}
		
	}

	@Override
	public State getStateById(int id) {
		
		return statesRepo.findById(id).orElseThrow(()->new ResourceAccessException("State not exist by this id:"+id));
	}

	@Override
	public void deleteStateById(int id) {
		try {
			statesRepo.findById(id);
			statesRepo.deleteById(id);
		} catch (Exception e) {
			throw new ResourceAccessException("State are not exist by this id:"+id);
		}

	}

}
