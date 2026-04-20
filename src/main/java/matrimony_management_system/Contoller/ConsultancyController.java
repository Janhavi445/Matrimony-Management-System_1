package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.ConsultancyDTO;
import matrimony_management_system.Entity.Consultancy;
import matrimony_management_system.Entity.District;
import matrimony_management_system.Entity.State;

import matrimony_management_system.Entity.Taluka;
import matrimony_management_system.Service.ConsultancyService;
import matrimony_management_system.Service.DistrictService;
import matrimony_management_system.Service.StateService;
import matrimony_management_system.Service.TalukaService;

@RestController
@RequestMapping("/consultancy")
public class ConsultancyController {

    @Autowired
    private ConsultancyService consultancyService;

    @Autowired
    private StateService stateService;

    @Autowired
    private DistrictService districtService;

    @Autowired
    private TalukaService talukaService;

    @PostMapping("/saveConsultancy")
    public ResponseEntity<Consultancy> saveConsultancy(@Valid @RequestBody ConsultancyDTO consultancyDTO) {
       
        Consultancy consultancy = new Consultancy();
        consultancy.setName(consultancyDTO.getName());
        consultancy.setEmail(consultancyDTO.getEmail());
        consultancy.setPhoneNo(consultancyDTO.getPhone());
        consultancy.setAddress(consultancyDTO.getAddress());
        
        Consultancy saved = consultancyService.saveConsultancy(consultancy);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getConsultancy")
    public ResponseEntity<List<Consultancy>> getAllConsultancies() {
        List<Consultancy> consultancies = consultancyService.getAllConsultanc();
        if (consultancies == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(consultancies, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Consultancy> getConsultancyById(@PathVariable("id") int id) {
        Consultancy consultancy = consultancyService.getConsultancById(id);
        if (consultancy == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(consultancy, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Consultancy> updateConsultancy(@Valid @PathVariable("id") int id, @RequestBody ConsultancyDTO consultancyDTO) {
        Consultancy consultancy = consultancyService.getConsultancById(id);
       
        consultancy.setName(consultancyDTO.getName());
        consultancy.setEmail(consultancyDTO.getEmail());
        consultancy.setPhoneNo(consultancyDTO.getPhone());
        consultancy.setAddress(consultancyDTO.getAddress());

        Consultancy updated = consultancyService.saveConsultancy(consultancy);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConsultancy(@PathVariable("id") int id) {
        Consultancy consultancy = consultancyService.getConsultancById(id);
        if (consultancy == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        consultancyService.deleteConsultancyById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}