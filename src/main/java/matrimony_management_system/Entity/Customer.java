package matrimony_management_system.Entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String customerName;

    @ManyToOne
	@JoinColumn(name = "consultancy_id")
	@JsonIgnoreProperties(value = "consultancy_id", allowSetters = true)
    private Consultancy consultancy_id;
    
    @ManyToOne
   	@JoinColumn(name = "religion_id")
   	@JsonIgnoreProperties(value = "religion_id", allowSetters = true)
    private Religion religion_id;
    
    @ManyToOne
   	@JoinColumn(name = "cast_id")
   	@JsonIgnoreProperties(value = "cast_id", allowSetters = true)
    private Caste caste_id;
    
    @ManyToOne
   	@JoinColumn(name = "subcaste_id")
   	@JsonIgnoreProperties(value = "subcaste_id", allowSetters = true)
    private Subcaste subcaste_id;

    @ManyToOne
	@JoinColumn(name = "state_id")
	@JsonIgnoreProperties(value = "state_id", allowSetters = true)
    private State state_id;

    @ManyToOne
	@JoinColumn(name = "district_id")
	@JsonIgnoreProperties(value = "district_id", allowSetters = true)
    private District district_id;

    @ManyToOne
	@JoinColumn(name = "taluka_id")
	@JsonIgnoreProperties(value = "taluka_id", allowSetters = true)
    private Taluka taluka_id;

    @ManyToOne
	@JoinColumn(name = "village_id")
	@JsonIgnoreProperties(value = "village_id", allowSetters = true)
    private Village village_id;

    private String email;

    private String password;

    private Long phoneNo;

    private Boolean isActive = true;

    private Boolean isBlocked = false;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}