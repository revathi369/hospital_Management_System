package in.sf.hospitalManagementSystem.models;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Builder
@Table(name = "Appointment")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientId;
    private Long doctorId;
    private String date;
}
