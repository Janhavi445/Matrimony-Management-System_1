package matrimony_management_system.Service;

import java.util.List;

import matrimony_management_system.Entity.State;


public interface StateService {

	State saveState(State state);

	List<State> getAllStates();

	State getStateById(int id);

	void deleteStateById(int id);

}