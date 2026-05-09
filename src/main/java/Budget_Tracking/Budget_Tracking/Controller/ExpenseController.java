//package Budget_Tracking.Budget_Tracking.Controller;
//
//import Budget_Tracking.Budget_Tracking.DTOs.ExpenseDTO;
//import Budget_Tracking.Budget_Tracking.Entity.Expense;
//import Budget_Tracking.Budget_Tracking.Services.ExpenseService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/expense")
//@CrossOrigin
//public class ExpenseController {
//    @Autowired
//    private ExpenseService service;
//
//    @PostMapping
//    public Expense add(@RequestBody ExpenseDTO dto) {
//        return service.addExpense(dto);
//    }
//
//    @GetMapping
//    public List<Expense> all() {
//        return service.getAll();
//    }
//}
