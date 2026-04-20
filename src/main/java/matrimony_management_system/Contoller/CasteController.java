package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.CasteDTO;
import matrimony_management_system.Entity.Caste;
import matrimony_management_system.Entity.Religion;
import matrimony_management_system.Service.CastService;
import matrimony_management_system.Service.ReligionService;

@RestController
@RequestMapping("/caste")
public class CasteController {

    @Autowired
    private CastService castService;

    @Autowired
    private ReligionService religionService;

    @PostMapping("/saveCaste")
    public ResponseEntity<Caste> saveCaste(@Valid @RequestBody CasteDTO casteDTO) {
        Caste caste = new Caste();
        caste.setCaste_name(casteDTO.getCast_name());
        Religion religion = religionService.getReligionById(casteDTO.getReligionId().intValue());
        if (religion == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        caste.setReligion_id(religion);
        Caste saved = castService.saveCast(caste);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getCaste")
    public ResponseEntity<List<Caste>> getAllCastes() {
        List<Caste> castes = castService.getAllCast();
        if (castes == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(castes, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Caste> getCasteById(@PathVariable("id") int id) {
        Caste caste = castService.getCastById(id);
        if (caste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(caste, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Caste> updateCaste(@Valid @PathVariable("id") int id, @RequestBody CasteDTO casteDTO) {
        Caste caste = castService.getCastById(id);
        if (caste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        caste.setCaste_name(casteDTO.getCast_name());
        Religion religion = religionService.getReligionById(casteDTO.getReligionId().intValue());
        if (religion == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        caste.setReligion_id(religion);
        Caste updated = castService.saveCast(caste);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCaste(@PathVariable("id") int id) {
        Caste caste = castService.getCastById(id);
        if (caste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        castService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}