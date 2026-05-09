package Budget_Tracking.Budget_Tracking.Repository;

import Budget_Tracking.Budget_Tracking.Entity.Income;
import Budget_Tracking.Budget_Tracking.Entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncomeRepository extends JpaRepository<Income,Long> {
    List<Income> findByUser(User user);
    @Transactional
    void deleteByUser(User user);

}
