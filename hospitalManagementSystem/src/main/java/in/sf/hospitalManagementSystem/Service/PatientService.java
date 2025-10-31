package in.sf.hospitalManagementSystem.Service;

import in.sf.hospitalManagementSystem.Repository.PatientRepository;
import in.sf.hospitalManagementSystem.models.Patient;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
public class PatientService {

    private static final org.slf4j.Logger logger = LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatientRepository patientRepository;
    public Page<Patient> getAllPatients(int page, int size){
    //public List<Patient> getAllPatients(){
        try{

            //ideally interacts with the repository Layer
            //System.out.println("Into Service layer");
             Pageable pageable = PageRequest.of(page, size);
            return (patientRepository.findAll(pageable));
            //return patientRepository.findAll();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching all patients: {}", e.getMessage());
            return null;
        }
    }

    public Patient getPatientById(Long id){
        try{
            //System.out.println("Into Service layer");
            Optional<Patient> patient =  patientRepository.findById(id);
            return patient.orElse(null);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching a patients{} : {}",id, e.getMessage());
            return null;
        }
    }

    public Patient createPatient( Patient patient){
        try{
            //System.out.println("Into Service layer");
            return patientRepository.save(patient);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while creating a patients : {}", e.getMessage());
            return null;
        }
    }

    public void deletePatient( Long id){
        try{
            System.out.println("Deleted the patient");
            patientRepository.deleteById(id);

            //return null;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while deleting a patients{} : {}",id, e.getMessage());
            //return null;
        }
    }

    public Patient updatePatient(Long id, Patient patient){
        try{
            //System.out.println("Into Service layer");
            Optional<Patient> existingPatient = patientRepository.findById(id);
            if(existingPatient.isPresent()){
                Patient p = existingPatient.get();
                p.setName(patient.getName());
                p.setAge(patient.getAge());
                p.setGender(patient.getGender());
                patientRepository.save(p);

                return patient;
            }
            else{
                logger.error("Patient with id {} not present", id);
                return null;
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while updating a patients{} : {}",id, e.getMessage());
        }
        return patient;
    }
}
