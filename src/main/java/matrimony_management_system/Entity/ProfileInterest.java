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
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "profile_interests")
public class ProfileInterest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
   	@JoinColumn(name = "from_customer_id")
   	@JsonIgnoreProperties(value = "from_customer", allowSetters = true)
    private Customer from_customer_id;

    @ManyToOne
   	@JoinColumn(name = "to_customer_id")
   	@JsonIgnoreProperties(value = "to_customer", allowSetters = true)
    private Customer to_customer_id;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}