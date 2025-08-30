package Project.com.example.onlineCourse.domain.auth.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class BlackListTokenService {
  private final StringRedisTemplate redisTemplate;

  public void blackListToken(String token, long expirationInMillis) {
    redisTemplate.opsForValue().set(token, "blacklisted", expirationInMillis, TimeUnit.MILLISECONDS);
  }

  public boolean isBlackListed(String token) {
    return Boolean.TRUE.equals(redisTemplate.hasKey(token));
  }
}
