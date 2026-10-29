
package my.stiwk2124.userlist.repository;

import my.stiwk2124.userlist.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
