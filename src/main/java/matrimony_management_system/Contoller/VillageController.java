package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.VillageDTO;
import matrimony_management_system.Entity.Taluka;
import matrimony_management_system.Entity.Village;
import matrimony_management_system.Service.TalukaService;
import matrimony_management_system.Service.VillageService;

@RestController
@RequestMapping("/village")
public class VillageController {

    @Autowired
    private VillageService villageService;

    @Autowired
    private TalukaService talukaService;

    @PostMapping("/saveVillage")
    public ResponseEntity<Village> saveVillage(@Valid @RequestBody VillageDTO villageDTO) {
        Taluka taluka = talukaService.getTalukaById(villageDTO.getTaluka_id().intValue());
        if (taluka == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Village village = new Village();
        village.setName(villageDTO.getName());
        village.setTaluka_id(taluka);
        Village saved = villageService.saveVillage(village);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getVillage")
    public ResponseEntity<List<Village>> getAllVillages() {
        List<Village> villages = villageService.getAllVillages();
        if (villages == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(villages, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Village> getVillageById(@PathVariable("id") int id) {
        Village village = villageService.getVillageById(id);
        if (village == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(village, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Village> updateVillage(@Valid @PathVariable("id") int id, @RequestBody VillageDTO villageDTO) {
        Village village = villageService.getVillageById(id);
        if (village == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Taluka taluka = talukaService.getTalukaById(villageDTO.getTaluka_id().intValue());
        if (taluka == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        village.setName(villageDTO.getName());
        village.setTaluka_id(taluka);
        Village updated = villageService.saveVillage(village);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVillage(@PathVariable("id") int id) {
        Village village = villageService.getVillageById(id);
        if (village == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        villageService.deleteVillageById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}