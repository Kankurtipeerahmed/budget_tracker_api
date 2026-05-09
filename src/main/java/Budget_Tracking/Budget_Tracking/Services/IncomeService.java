package Budget_Tracking.Budget_Tracking.Services;

import Budget_Tracking.Budget_Tracking.DTOs.AddIncomeDTO;
import Budget_Tracking.Budget_Tracking.DTOs.IncomeResponseDTO;
import Budget_Tracking.Budget_Tracking.Entity.Income;
import Budget_Tracking.Budget_Tracking.Entity.User;
import Budget_Tracking.Budget_Tracking.Repository.IncomeRepository;
import Budget_Tracking.Budget_Tracking.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IncomeService {
    @Autowired
    private IncomeRepository incomeRepo;
    @Autowired  private UserRepository userRepo;
    @Transactional
    public double setIncome(String email,double amount){

        User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
        if (amount<=0){
            throw  new RuntimeException("income must be greater than zero");
        }
        user.setTotalincome(amount);
        userRepo.save(user);
        return amount;
    }
  @Transactional
  public double addIncome(String email, AddIncomeDTO dto){
        User user1 = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
      if(user1.getTotalincome()<=0){
          throw  new RuntimeException("Please set income first");
      }
      if(dto.getAmount()<=0){
          throw new RuntimeException("income amount must be greater than zero");
      }
      Income income = new Income();
      income.setUser(user1);
      income.setDate(dto.getDate() !=null ? dto.getDate(): LocalDate.now());
      income.setDescription(dto.getDescription());
      income.setAmount(dto.getAmount());
      income.setUser(user1);
      incomeRepo.save(income);

      user1.setTotalincome(user1.getTotalincome()+ dto.getAmount());
      userRepo.save(user1);
      return user1.getTotalincome();

  }
  public double getTotalIncome(String email){
        User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
        return user.getTotalincome();
  }
  @Transactional
    public void resetIncome(String email){
        User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
        incomeRepo.deleteByUser(user);
        user.setTotalincome(0);
        userRepo.save(user);
  }
  public List<IncomeResponseDTO> getAllIncomes(String email){
        User user=userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
        return incomeRepo.findByUser(user).stream().map(i-> new IncomeResponseDTO(
                i.getId(),
                i.getAmount(),
                i.getCategory(),
                i.getDescription(),
                i.getDate()
        )).toList();
  }
}
