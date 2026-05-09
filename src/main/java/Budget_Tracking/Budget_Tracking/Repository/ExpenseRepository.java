package Budget_Tracking.Budget_Tracking.Repository;

import Budget_Tracking.Budget_Tracking.Entity.Expense;
import Budget_Tracking.Budget_Tracking.Entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {
    List<Expense> findByUser(User user);
    @Transactional
    void deleteByUser(User user);
}
