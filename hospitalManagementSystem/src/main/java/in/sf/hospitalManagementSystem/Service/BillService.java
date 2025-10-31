package in.sf.hospitalManagementSystem.Service;



import in.sf.hospitalManagementSystem.Repository.BillRepository;
import in.sf.hospitalManagementSystem.models.Bill;
import in.sf.hospitalManagementSystem.models.Doctor;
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
public class BillService {

    @Autowired
    private BillRepository billRepository;
    private static final Logger logger = LoggerFactory.getLogger(BillService.class);
    public Page<Bill> getAllBills(int page, int size){
        try{

            //ideally interacts with the repository Layer
            System.out.println("Into Service layer");
            Pageable pageable = PageRequest.of(page, size);
            return (billRepository.findAll(pageable));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching all bills : {}", e.getMessage());
            return null;
        }
    }

    public Bill getBillById(Long id){
        try{
            Optional<Bill> bill =  billRepository.findById(id);
            return bill.orElse(null);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while fetching a bill {}: {}",id, e.getMessage());
            return null;
        }
    }

    public Bill createBill( Bill bill){
        try{
            System.out.println("Into Service layer");
            return billRepository.save(bill);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while creating a bill : {}", e.getMessage());
            return null;
        }
    }

    public void deleteBill( Long id){
        try{
            System.out.println("Deleted the bill");
            billRepository.deleteById(id);
            //return null;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while deleting a bill {}: {}",id, e.getMessage());
            //return null;
        }
    }

    public Bill updateBill(Long id, Bill bill){
        try{
            Optional<Bill> existingBill= billRepository.findById(id);
            if(existingBill.isPresent()) {
                Bill b = existingBill.get();
                b.setPatientId(bill.getPatientId());
                b.setAmount(bill.getAmount());
                b.setStatus(bill.getStatus());
                billRepository.save(b);

                return bill;
            }

        }
        catch(Exception e){
            System.out.println(e.getMessage());
            logger.error("An error occurred while updating a bill {}: {}",id, e.getMessage());

        }
            return bill;
    }


}
