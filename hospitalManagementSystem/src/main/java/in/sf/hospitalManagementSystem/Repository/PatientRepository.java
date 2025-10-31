package in.sf.hospitalManagementSystem.Repository;

import in.sf.hospitalManagementSystem.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>{
    //here Long is the type of the entity primary type

    //The JpaRepository will provide all the CRUD operations internally, if we want another methods rather than these functions, we can add them here in this interface.



}
