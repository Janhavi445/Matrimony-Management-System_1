package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.ReligionDTO;
import matrimony_management_system.Entity.Religion;
import matrimony_management_system.Service.ReligionService;

@RestController
@RequestMapping("/religion")
public class ReligionController {

    @Autowired
    private ReligionService religionService;

    @PostMapping("/saveReligion")
    public ResponseEntity<Religion> saveReligion(@Valid @RequestBody ReligionDTO religionDTO) {
        Religion religion = new Religion();
        religion.setReligion_name(religionDTO.getReligion_name());
        Religion saved = religionService.saveReligion(religion);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getReligion")
    public ResponseEntity<List<Religion>> getAllReligions() {
        List<Religion> religions = religionService.getAllReligions();
        if (religions == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(religions, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Religion> getReligionById(@PathVariable("id") int id) {
        Religion religion = religionService.getReligionById(id);
        if (religion == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(religion, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Religion> updateReligion(@Valid @PathVariable("id") int id, @RequestBody ReligionDTO religionDTO) {
        Religion religion = religionService.getReligionById(id);
        if (religion == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        religion.setReligion_name(religionDTO.getReligion_name());
        Religion updated = religionService.saveReligion(religion);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReligion(@PathVariable("id") int id) {
        Religion religion = religionService.getReligionById(id);
        if (religion == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        religionService.deleteReligionById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}