package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.StateDTO;
import matrimony_management_system.Entity.State;
import matrimony_management_system.Service.StateService;

@RestController
@RequestMapping("/state")
public class StateController {

    @Autowired
    private StateService stateService;

    @PostMapping("/saveState")
    public ResponseEntity<State> saveState(@Valid @RequestBody StateDTO stateDTO) {
        State state = new State();
        state.setName(stateDTO.getName());
        State saved = stateService.saveState(state);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getState")
    public ResponseEntity<List<State>> getAllStates() {
        List<State> states = stateService.getAllStates();
        if (states == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(states, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<State> getStateById(@PathVariable("id") int id) {
        State state = stateService.getStateById(id);
        if (state == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(state, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<State> updateState(@Valid @PathVariable("id") int id, @RequestBody StateDTO stateDTO) {
        State state = stateService.getStateById(id);
        if (state == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        state.setName(stateDTO.getName());
        State updated = stateService.saveState(state);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteState(@PathVariable("id") int id) {
        State state = stateService.getStateById(id);
        if (state == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        stateService.deleteStateById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}