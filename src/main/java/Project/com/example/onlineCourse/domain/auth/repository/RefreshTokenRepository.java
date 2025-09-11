package Project.com.example.onlineCourse.domain.auth.repository;

import Project.com.example.onlineCourse.domain.entity.RefreshToken;
import Project.com.example.onlineCourse.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
  Optional<RefreshToken> findByToken(String token);

  void deleteByUser(User user);

}
