package Budget_Tracking.Budget_Tracking.Controller;


import Budget_Tracking.Budget_Tracking.DTOs.BudgetRequest;
import Budget_Tracking.Budget_Tracking.DTOs.ExpenseRequest;

import Budget_Tracking.Budget_Tracking.DTOs.ExpenseResponseDTO;
import Budget_Tracking.Budget_Tracking.Entity.Budget;
import Budget_Tracking.Budget_Tracking.Services.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("api/budget")
public class BudgetController {
    @Autowired
    private BudgetService budgetService;
    @PostMapping("/set")
    public Budget setBudget(
            @RequestParam String email,
            @RequestBody BudgetRequest request){
        return budgetService.setBudget(email,request.getBudget());
    }
//
    @PostMapping("/expense")
    public ResponseEntity <Budget> addExpense(@RequestParam String email,
                              @RequestBody ExpenseRequest request){

        return  ResponseEntity.ok(budgetService.addExpense(email,request));
    }
    @DeleteMapping("/reset")
    public ResponseEntity<String> resetAll(@RequestParam String email){
        budgetService.reset(email);
        return ResponseEntity.ok("All data reset");
    }
    @GetMapping("/get")
    public Budget budget (@RequestParam String email){
        return budgetService.getBudget(email);
    }
    @GetMapping("/all")
    public ResponseEntity<List<ExpenseResponseDTO>> allExpenses(@RequestParam String email){

        return ResponseEntity.ok(budgetService.getAllExpenses(email));
    }

}
