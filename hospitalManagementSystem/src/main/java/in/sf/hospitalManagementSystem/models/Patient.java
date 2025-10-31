package in.sf.hospitalManagementSystem.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Table(name = "Patient")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String gender;
    private int age;
}
