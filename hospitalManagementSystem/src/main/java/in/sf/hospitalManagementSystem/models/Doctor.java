package in.sf.hospitalManagementSystem.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Table(name = "Doctor")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String speciality;
}
