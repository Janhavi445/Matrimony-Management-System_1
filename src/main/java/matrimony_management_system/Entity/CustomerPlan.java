package matrimony_management_system.Entity;

import java.time.LocalDate;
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
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customer_plans")
public class CustomerPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
	@JoinColumn(name = "customer_id")
	@JsonIgnoreProperties(value = "customer_id", allowSetters = true)
    private Customer customer_id;

    @ManyToOne
	@JoinColumn(name = "plan_id")
	@JsonIgnoreProperties(value = "plan_id", allowSetters = true)
    private Plan plan_id;

    private LocalDate start_date;

    private LocalDate expiry_date;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    
    private String status;
}
