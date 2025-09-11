package Project.com.example.onlineCourse.domain.auth.service;

import Project.com.example.onlineCourse.domain.auth.repository.RefreshTokenRepository;
import Project.com.example.onlineCourse.domain.entity.RefreshToken;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenService {
  private final UserRepository userRepository;
  private final RefreshTokenRepository refreshTokenRepository;

  @Value("${jwt.refreshTokenExpirationTime}")
  private Long refreshTokenExpirationTime; // 7 days in milliseconds

  public RefreshToken createRefreshToken(Long userId) {
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
    refreshTokenRepository.deleteByUser(user);

    String token = UUID.randomUUID().toString();

    RefreshToken refreshToken = new RefreshToken();
    refreshToken.setUser(user);
    refreshToken.setExpireTime(Instant.now().plusMillis(refreshTokenExpirationTime));
    refreshToken.setToken(token);
    return refreshTokenRepository.save(refreshToken);
  }

  public Optional<RefreshToken> validateRefreshToken(String token) {
    return refreshTokenRepository.findByToken(token)
            .filter(rt -> rt.getExpireTime().isAfter(Instant.now()));
  }

  public void deleteRefreshToken(String token) {
    refreshTokenRepository.findByToken(token)
            .ifPresent(refreshTokenRepository::delete);
  }

  public void deleteRefreshTokenByUserId(Long userId) {
    userRepository.findById(userId).ifPresent(refreshTokenRepository::deleteByUser);
  }

}
