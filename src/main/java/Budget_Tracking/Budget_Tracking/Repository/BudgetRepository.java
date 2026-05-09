package Budget_Tracking.Budget_Tracking.Repository;

import Budget_Tracking.Budget_Tracking.Entity.Budget;

import Budget_Tracking.Budget_Tracking.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface BudgetRepository extends JpaRepository<Budget,Long> {
    Optional<Budget> findByUser(User user);
}
