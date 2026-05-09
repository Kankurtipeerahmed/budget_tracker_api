package Budget_Tracking.Budget_Tracking.Services;

import Budget_Tracking.Budget_Tracking.DTOs.ExpenseRequest;
import Budget_Tracking.Budget_Tracking.DTOs.ExpenseResponseDTO;
import Budget_Tracking.Budget_Tracking.Entity.Budget;

import Budget_Tracking.Budget_Tracking.Entity.Expense;
import Budget_Tracking.Budget_Tracking.Entity.User;
import Budget_Tracking.Budget_Tracking.Interfaces;
import Budget_Tracking.Budget_Tracking.Repository.BudgetRepository;
import Budget_Tracking.Budget_Tracking.Repository.ExpenseRepository;
import Budget_Tracking.Budget_Tracking.Repository.IncomeRepository;
import Budget_Tracking.Budget_Tracking.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BudgetService  implements Interfaces {
  @Autowired  private BudgetRepository budgetRepo;
   @Autowired private IncomeRepository incomeRepo;
  @Autowired  private ExpenseRepository expenseRepo;
  @Autowired  private UserRepository userRepo;

  public Budget setBudget(String email,double amount){
      User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
     Budget budget = budgetRepo.findByUser(user).orElse(new Budget());
     budget.setUser(user);
     budget.setTotalBudget(amount);
     budget.setRemainingBudget(amount);
     return budgetRepo.save(budget);
  }

  public Budget addExpense(String email, ExpenseRequest req){
      User user = userRepo.findByEmail(email).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with email: " + email));
      Budget budget = budgetRepo.findByUser(user).orElseThrow(()-> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Budget not set. Please set budget first." ));
      if(req.getAmount() <= 0){
          throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be greater than 0");
      }


      if(budget.getRemainingBudget() < req.getAmount())
          throw new RuntimeException("Insufficient balance");
      Expense expense = new Expense();
      expense.setAmount(req.getAmount());
      expense.setUser(user);
      expense.setCategory(req.getCategory());
      expense.setDescription(req.getDescription());
      expense.setDate(req.getDate());

      expenseRepo.save(expense);
      budget.setRemainingBudget(budget.getRemainingBudget() - req.getAmount());
      return budgetRepo.save(budget);
  }
public List<ExpenseResponseDTO> getAllExpenses(String email){
      User user =userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
   return expenseRepo.findByUser(user).stream().map(i-> new ExpenseResponseDTO(
           i.getId(),
           i.getAmount(),
           i.getCategory(),
           i.getDescription(),
           i.getDate()
   )).toList();
}

public void reset(@RequestParam String email){
      User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("No user found"));
//
      expenseRepo.deleteByUser(user);
      budgetRepo.findByUser(user).ifPresent(budgetRepo::delete);

      user.setTotalincome(0);


//      if(user.getIncomes()!=null)user.getIncomes().clear();
      if(user.getExpenses()!=null)user.getExpenses().clear();
    user.setBudget(null);
      userRepo.save(user);
}
public Budget getBudget(String email){
      User user =userRepo.findByEmail(email).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
      return budgetRepo.findByUser(user).orElseThrow(() -> new ResponseStatusException(
              HttpStatus.NOT_FOUND, "Budget not set"));
}

}
