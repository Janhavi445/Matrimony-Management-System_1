package matrimony_management_system.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.PlanDTO;
import matrimony_management_system.Entity.Plan;
import matrimony_management_system.Service.PlanService;

@RestController
@RequestMapping("/plan")
public class PlanController {

    @Autowired
    private PlanService planService;

    @PostMapping("/savePlan")
    public ResponseEntity<Plan> savePlan(@Valid @RequestBody PlanDTO planDTO) {
        Plan plan = new Plan();
        plan.setPlan_name(planDTO.getPlan_name());
        plan.setPrice(planDTO.getPrice());
        plan.setDuration_days(planDTO.getDuration_days());
        plan.setDescription(planDTO.getDescription());
        Plan saved = planService.savePlan(plan);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/getPlan")
    public ResponseEntity<List<Plan>> getAllPlans() {
        List<Plan> plans = planService.getAllPlans();
        if (plans == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(plans, HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plan> getPlanById(@PathVariable("id") int id) {
        Plan plan = planService.getPlanById(id);
        if (plan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(plan, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plan> updatePlan(@Valid @PathVariable("id") int id, @RequestBody PlanDTO planDTO) {
        Plan plan = planService.getPlanById(id);
        if (plan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        plan.setPlan_name(planDTO.getPlan_name());
        plan.setPrice(planDTO.getPrice());
        plan.setDuration_days(planDTO.getDuration_days());
        plan.setDescription(planDTO.getDescription());
        Plan updated = planService.savePlan(plan);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlan(@PathVariable("id") int id) {
        Plan plan = planService.getPlanById(id);
        if (plan == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        planService.deletePlanById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}