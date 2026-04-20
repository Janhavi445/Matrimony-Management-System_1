package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.SubcasteDTO;
import matrimony_management_system.Entity.Caste;
import matrimony_management_system.Entity.Subcaste;
import matrimony_management_system.Service.CastService;
import matrimony_management_system.Service.SubcasteService;

@RestController
@RequestMapping("/subcaste")
public class SubcasteController {

    @Autowired
    private SubcasteService subcasteService;

    @Autowired
    private CastService castService;

    @PostMapping("/saveSubcaste")
    public ResponseEntity<Subcaste> saveSubcaste(@Valid @RequestBody SubcasteDTO subcasteDTO) {
        Caste caste = castService.getCastById(subcasteDTO.getCaste_id().intValue());
        if (caste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Subcaste subcaste = new Subcaste();
        subcaste.setSubcaste_name(subcasteDTO.getSubcast_name());
        subcaste.setCaste_id(caste);
        Subcaste saved = subcasteService.saveSubcaste(subcaste);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getSubcaste")
    public ResponseEntity<List<Subcaste>> getAllSubcastes() {
        List<Subcaste> subcastes = subcasteService.getAllSubcastes();
        if (subcastes == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(subcastes, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subcaste> getSubcasteById(@PathVariable("id") int id) {
        Subcaste subcaste = subcasteService.getSubcasteById(id);
        if (subcaste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(subcaste, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subcaste> updateSubcaste(@Valid @PathVariable("id") int id, @RequestBody SubcasteDTO subcasteDTO) {
        Subcaste subcaste = subcasteService.getSubcasteById(id);
        if (subcaste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Caste caste = castService.getCastById(subcasteDTO.getCaste_id().intValue());
        if (caste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        subcaste.setSubcaste_name(subcasteDTO.getSubcast_name());
        subcaste.setCaste_id(caste);
        Subcaste updated = subcasteService.saveSubcaste(subcaste);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubcaste(@PathVariable("id") int id) {
        Subcaste subcaste = subcasteService.getSubcasteById(id);
        if (subcaste == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        subcasteService.deleteSubcasteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}