package in.sf.hospitalManagementSystem.Service;


import in.sf.hospitalManagementSystem.Repository.DoctorRepository;
import in.sf.hospitalManagementSystem.models.Doctor;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;
    private static final org.slf4j.Logger logger = LoggerFactory.getLogger(DoctorService.class);
    public Page<Doctor> getAllDoctors(int page, int size){
        try{

            //ideally interacts with the repository Layer
            Pageable pageable = PageRequest.of(page, size);
            return (doctorRepository.findAll(pageable));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching all doctors: {}", e.getMessage());
            return null;
        }
    }

    public Doctor getDoctorById(Long id){
        try{
            Optional<Doctor> doctor =  doctorRepository.findById(id);
            return doctor.orElse(null);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching a doctor {}: {}",id, e.getMessage());
            return null;
        }
    }

    public Doctor createDoctor( Doctor doctor){
        try{
            System.out.println("Into Service layer");
            return doctorRepository.save(doctor);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while creating a doctor : {}", e.getMessage());
            return null;
        }
    }

    public void deleteDoctor( Long id){
        try{
            System.out.println("Deleted the doctor");
            doctorRepository.deleteById(id);
            //return null;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while deleting a doctor {}: {}",id, e.getMessage());
            //return null;
        }
    }

    public Doctor updateDoctor(Long id, Doctor doctor){
        try{
            Optional<Doctor> existingDoctor = doctorRepository.findById(id);
            if(existingDoctor.isPresent()) {
                Doctor d = existingDoctor.get();
                d.setName(doctor.getName());
                d.setSpeciality(doctor.getSpeciality());
                doctorRepository.save(d);

                return doctor;
            }

        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while updating a doctor {}: {}",id, e.getMessage());


        }
        return null;
    }


}
