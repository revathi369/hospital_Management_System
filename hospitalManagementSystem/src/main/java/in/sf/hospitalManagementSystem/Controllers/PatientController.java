package in.sf.hospitalManagementSystem.Controllers;

import in.sf.hospitalManagementSystem.Service.PatientService;
import in.sf.hospitalManagementSystem.models.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    @Autowired //used to automatic dependency injection -> telling spring to automatically provide dependency to this class for this object whenever it is created
    private PatientService patientService;


    @GetMapping
    public Page<Patient> getAllPatients(@RequestParam(defaultValue =  "0") int page,@RequestParam(defaultValue = "3") int size){
    //public List<Patient> getAllPatients(){
        //jpaRepository helps the Pagination concept to implement
        System.out.println("Fetching the patients");
        //return patientService.getAllPatients();
        return (Page<Patient>) patientService.getAllPatients(page, size);

    }
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient){
        System.out.println("Creating Patient");
        return patientService.createPatient(patient);
    }

    @GetMapping("/{id}")
    public Patient getPatientByID(@PathVariable Long id){
        System.out.println("Fetching patient by id");
        return patientService.getPatientById(id);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id){
        System.out.println("Deleting the patient");
        patientService.deletePatient(id);
    }

    @PutMapping("/{id}")
    public void updatePatient(@PathVariable Long id, @RequestBody Patient patient){
        System.out.println("Patient updated successfully");
        patientService.updatePatient(id, patient);
    }



}
//Controllers -> Service Layer(contains logic) ->Repository (taking req and turns into query and interacts with db)