package in.sf.hospitalManagementSystem.Controllers;


import in.sf.hospitalManagementSystem.Service.AppointmentService;
import in.sf.hospitalManagementSystem.models.Appointment;
import in.sf.hospitalManagementSystem.models.Doctor;
import in.sf.hospitalManagementSystem.models.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    @GetMapping
    public Page<Appointment> getAllAppointments(@RequestParam(defaultValue = "0")int page,
                                                @RequestParam(defaultValue = "1")int size){
        System.out.println("Fetching the Appointment");
        return appointmentService.getAllAppointments(page, size);
    }
    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment){
        System.out.println("Creating Appointment");
        return appointmentService.createAppointment(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentByID(@PathVariable Long id){
        System.out.println("Fetching Appointment by id");
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id){
        System.out.println("Deleting the Appointment");
        appointmentService.deleteAppointment(id);
    }

    @PutMapping("/{id}")
    public void updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment){
        System.out.println("Appointment updated successfully");
        appointmentService.updateAppointment(id, appointment);
    }


}
