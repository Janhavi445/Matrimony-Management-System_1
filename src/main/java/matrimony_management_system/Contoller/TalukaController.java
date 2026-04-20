package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.TalukaDTO;
import matrimony_management_system.Entity.District;
import matrimony_management_system.Entity.Taluka;
import matrimony_management_system.Service.DistrictService;
import matrimony_management_system.Service.TalukaService;

@RestController
@RequestMapping("/taluka")
public class TalukaController {

    @Autowired
    private TalukaService talukaService;

    @Autowired
    private DistrictService districtService;

    @PostMapping("/saveTaluka")
    public ResponseEntity<Taluka> saveTaluka(@Valid @RequestBody TalukaDTO talukaDTO) {
        District district = districtService.getDistrictById(talukaDTO.getDistrict_id().intValue());
        if (district == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Taluka taluka = new Taluka();
        taluka.setName(talukaDTO.getName());
        taluka.setDistrict_id(district);
        Taluka saved = talukaService.saveTaluka(taluka);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getTaluka")
    public ResponseEntity<List<Taluka>> getAllTalukas() {
        List<Taluka> talukas = talukaService.getAllTalukas();
        if (talukas == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(talukas, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Taluka> getTalukaById(@PathVariable("id") int id) {
        Taluka taluka = talukaService.getTalukaById(id);
        if (taluka == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(taluka, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Taluka> updateTaluka(@Valid @PathVariable("id") int id, @RequestBody TalukaDTO talukaDTO) {
        Taluka taluka = talukaService.getTalukaById(id);
        if (taluka == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        District district = districtService.getDistrictById(talukaDTO.getDistrict_id().intValue());
        if (district == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        taluka.setName(talukaDTO.getName());
        taluka.setDistrict_id(district);
        Taluka updated = talukaService.saveTaluka(taluka);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaluka(@PathVariable("id") int id) {
        Taluka taluka = talukaService.getTalukaById(id);
        if (taluka == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        talukaService.deleteTalukaById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}