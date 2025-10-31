package in.sf.hospitalManagementSystem.Service;


import in.sf.hospitalManagementSystem.Repository.AppointmentRepository;
import in.sf.hospitalManagementSystem.models.Appointment;
import in.sf.hospitalManagementSystem.models.Bill;
import in.sf.hospitalManagementSystem.models.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;
    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);
    public Page<Appointment> getAllAppointments(int page, int size){
        try{

            //ideally interacts with the repository Layer
            System.out.println("Into Service layer");
            Pageable pageable = PageRequest.of(page, size);
            return (appointmentRepository.findAll(pageable));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching all appointments : {}", e.getMessage());
            return null;
        }
    }

    public Appointment getAppointmentById(Long id){
        try{
            Optional<Appointment> appointment =  appointmentRepository.findById(id);
            return appointment.orElse(null);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching an appointment {}: {}",id, e.getMessage());
            return null;
        }
    }

    public Appointment createAppointment( Appointment appointment){
        try{
            System.out.println("Into Service layer");
            return appointmentRepository.save(appointment);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while creating an appointment : {}",e.getMessage());
            return null;
        }
    }

    public void deleteAppointment( Long id){
        try{
            System.out.println("Deleted the appointment");
            appointmentRepository.deleteById(id);
            //return null;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while deleting an appointment {}: {}",id, e.getMessage());
            //return null;
        }
    }

    public Appointment updateAppointment(Long id, Appointment appointment){
        try{
            Optional<Appointment> existingAppointment= appointmentRepository.findById(id);
            if(existingAppointment.isPresent()) {
                Appointment a = existingAppointment.get();
                a.setPatientId(appointment.getPatientId());
                a.setDoctorId(appointment.getDoctorId());
                a.setDate(appointment.getDate());
                appointmentRepository.save(a);

                return appointment;
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while updating an appointment {}: {}",id, e.getMessage());

        }
        return null;
    }

}
