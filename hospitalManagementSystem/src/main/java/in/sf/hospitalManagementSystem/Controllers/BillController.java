package in.sf.hospitalManagementSystem.Controllers;


import in.sf.hospitalManagementSystem.Service.BillService;
import in.sf.hospitalManagementSystem.models.Appointment;
import in.sf.hospitalManagementSystem.models.Bill;
import in.sf.hospitalManagementSystem.models.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping
    public Page<Bill> getAllBills(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "1")int size){
        System.out.println("Fetching the Bill");
        return (Page<Bill>) billService.getAllBills(page, size);
    }
    @PostMapping
    public Bill createBill(@RequestBody Bill bill){
        System.out.println("Creating Bill");
        return billService.createBill(bill);
    }

    @GetMapping("/{id}")
    public Bill getBillByID(@PathVariable Long id){
        System.out.println("Fetching Bill by id");
        return billService.getBillById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id){
        System.out.println("Deleting the Bill");
        billService.deleteBill(id);
    }

    @PutMapping("/{id}")
    public void updateBill(@PathVariable Long id, @RequestBody Bill bill){
        System.out.println("Bill updated successfully");
        billService.updateBill(id, bill);
    }



}
