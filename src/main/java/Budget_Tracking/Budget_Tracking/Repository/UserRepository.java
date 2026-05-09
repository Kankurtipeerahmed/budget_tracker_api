package Budget_Tracking.Budget_Tracking.Repository;

import Budget_Tracking.Budget_Tracking.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <User,Long>{
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
    Optional<User> findByMobile(String mobile);
}
