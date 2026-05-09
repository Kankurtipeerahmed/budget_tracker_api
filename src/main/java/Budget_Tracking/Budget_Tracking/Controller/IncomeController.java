package Budget_Tracking.Budget_Tracking.Controller;

import Budget_Tracking.Budget_Tracking.DTOs.IncomeResponseDTO;
import Budget_Tracking.Budget_Tracking.DTOs.SetIncomeDTO;
import Budget_Tracking.Budget_Tracking.DTOs.AddIncomeDTO;


import Budget_Tracking.Budget_Tracking.Repository.UserRepository;


import Budget_Tracking.Budget_Tracking.Services.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/income")
@CrossOrigin(origins = "http://localhost:3000")
public class IncomeController {
    @Autowired
   private IncomeService incomeService;
    @Autowired
    UserRepository userRepository;

    @PostMapping("/set")
    public ResponseEntity<Double>setIncome(@RequestParam String email, @RequestBody SetIncomeDTO request){
        double totalIncome =incomeService.setIncome(email, request.getAmount());

        return ResponseEntity.ok(totalIncome);
    }
    @PostMapping("/add")
        public ResponseEntity<Double> addIncome(@RequestParam String email,@RequestBody AddIncomeDTO request){
        double total = incomeService.addIncome(email,request);
        return  ResponseEntity.ok(total);
    }
    @GetMapping("/total")
    public ResponseEntity<Double> totalIncome(@RequestParam String email){
//        User user =userRepository.findByEmail(email).orElseThrow();
        return ResponseEntity.ok(incomeService.getTotalIncome(email));
    }
    @DeleteMapping("/reset")
    public ResponseEntity<String> resetIncome(@RequestParam String email){

        incomeService.resetIncome(email);
        return ResponseEntity.ok("income reset successfylly");
    }
    @GetMapping("/all")
    public ResponseEntity<List<IncomeResponseDTO>>all(@RequestParam String email){
        return ResponseEntity.ok(incomeService.getAllIncomes(email));
    }
}
