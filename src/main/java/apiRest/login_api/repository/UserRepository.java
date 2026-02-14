package apiRest.login_api.repository;

import apiRest.login_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

//stockage
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
