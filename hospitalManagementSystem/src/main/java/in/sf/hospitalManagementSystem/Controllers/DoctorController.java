package in.sf.hospitalManagementSystem.Controllers;

import in.sf.hospitalManagementSystem.Service.DoctorService;
import in.sf.hospitalManagementSystem.models.Doctor;
import in.sf.hospitalManagementSystem.models.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;
    @GetMapping
    public Page<Doctor> getAllDoctors(@RequestParam(defaultValue =  "0") int page, @RequestParam(defaultValue = "3") int size){

        System.out.println("Fetching the Doctors");
        return (Page<Doctor>) doctorService.getAllDoctors(page, size);
    }
    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor){
        System.out.println("Creating Doctor");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorByID(@PathVariable Long id){
        System.out.println("Fetching Doctor by id");
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
        System.out.println("Deleting the Doctor");
        doctorService.deleteDoctor(id);
    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor){
        System.out.println("Doctor updated successfully");
        doctorService.updateDoctor(id, doctor);
    }


}
