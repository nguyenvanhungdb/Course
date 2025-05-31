package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//import java.lang.ScopedValue;


public interface UserRepository extends JpaRepository<User, Long> {
//    <T> ScopedValue<T> findByUsername(String name);
    Optional<User> findByName(String name);
}
