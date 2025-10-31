package in.sf.hospitalManagementSystem.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Table(name = "Bill")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientId;
    private double amount;
    private String status;


}
