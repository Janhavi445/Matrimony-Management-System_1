package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.DistrictDTO;
import matrimony_management_system.Entity.District;
import matrimony_management_system.Entity.State;

import matrimony_management_system.Service.DistrictService;
import matrimony_management_system.Service.StateService;

@RestController
@RequestMapping("/district")
public class DistrictController {

    @Autowired
    private DistrictService districtService;

    @Autowired
    private StateService stateService;

    @PostMapping("/saveDistrict")
    public ResponseEntity<District> saveDistrict(@Valid @RequestBody DistrictDTO districtDTO) {
        State state = stateService.getStateById(districtDTO.getState_id().intValue());
        if (state == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        District district = new District();
        district.setName(districtDTO.getName());
        district.setState_id(state);
        District saved = districtService.saveDistrict(district);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getDistrict")
    public ResponseEntity<List<District>> getAllDistricts() {
        List<District> districts = districtService.getAllDistricts();
        if (districts == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(districts, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<District> getDistrictById(@PathVariable("id") int id) {
        District district = districtService.getDistrictById(id);
        if (district == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(district, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<District> updateDistrict(@Valid @PathVariable("id") int id, @RequestBody DistrictDTO districtDTO) {
        District district = districtService.getDistrictById(id);
        if (district == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        State state = stateService.getStateById(districtDTO.getState_id().intValue());
        if (state == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        district.setName(districtDTO.getName());
        district.setState_id(state);
        District updated = districtService.saveDistrict(district);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDistrict(@PathVariable("id") int id) {
        District district = districtService.getDistrictById(id);
        if (district == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        districtService.deleteDistrictById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}