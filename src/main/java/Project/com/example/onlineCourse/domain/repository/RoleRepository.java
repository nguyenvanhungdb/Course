package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
  Optional<Role> findByName(String name);

}
