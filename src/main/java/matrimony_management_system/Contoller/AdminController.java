package matrimony_management_system.Contoller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import jakarta.validation.Valid;
import matrimony_management_system.DTO.AdminDTO;
import matrimony_management_system.Entity.Admin;
import matrimony_management_system.Repository.AdminRepo;
import matrimony_management_system.Security.PasswordEncoderConfig;
import matrimony_management_system.Service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {



	@Autowired
	public AdminService adminService;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@PostMapping("/saveAdmin")
	public ResponseEntity<Admin> saveAdmin(@Valid @RequestBody AdminDTO adminDTO) {

		Admin admin = new Admin();
		admin.setName(adminDTO.getName());
		admin.setEmail(adminDTO.getEmail());
		admin.setCreatedAt(LocalDateTime.now());
		admin.setUpdatedAt(LocalDateTime.now());
		
		admin.setPassword(passwordEncoder.encode(adminDTO.getPassword()));

		Admin saveAdmin = adminService.save(admin);

		return new ResponseEntity<Admin>(saveAdmin, HttpStatus.OK);

	}

	@GetMapping("/getAdmin")
	public ResponseEntity<List<Admin>> getAllAdminData() {

		List<Admin> admin = adminService.getAllAdmin();

		if (admin == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(admin, HttpStatus.FOUND);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Admin> getAdminById(@PathVariable("id") int id, @RequestBody AdminDTO adminDTO) {
		Admin admin = adminService.getById(id);

		if (admin == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<Admin>(admin, HttpStatus.OK);

	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Admin> UpdateAdmin(@Valid @PathVariable ("id") int id, @RequestBody AdminDTO adminDTO){
		Admin admin = adminService.getById(id);

		if (admin == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		admin.setName(adminDTO.getName());
		admin.setEmail(adminDTO.getEmail());
		admin.setCreatedAt(LocalDateTime.now());
		admin.setUpdatedAt(LocalDateTime.now());
		
		admin.setPassword(passwordEncoder.encode(adminDTO.getPassword()));

		return new ResponseEntity<Admin>(admin, HttpStatus.OK);

	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void>  deleteAdmin(@PathVariable("id") int id , @RequestBody AdminDTO adminDTO) {
		Admin admin= adminService.getById(id);
		
		if(admin==null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		adminService.deleteById(id);
		return new ResponseEntity<>(HttpStatus.MOVED_PERMANENTLY);
	}
}
