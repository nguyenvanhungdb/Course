package Project.com.example.onlineCourse.domain.auth.service;

import Project.com.example.onlineCourse.domain.auth.dto.AuthResponse;
import Project.com.example.onlineCourse.domain.auth.dto.LoginRequest;
import Project.com.example.onlineCourse.domain.auth.dto.LogoutRequest;
import Project.com.example.onlineCourse.domain.auth.dto.RefreshTokenRequest;
import Project.com.example.onlineCourse.domain.auth.security.JwtUtil;
import Project.com.example.onlineCourse.domain.entity.RefreshToken;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {
  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;
  private final UserRepository userRepository;
  private final TokenService tokenService;
  private final BlackListTokenService blackListTokenService;


  public AuthResponse login(LoginRequest request) {
    Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
    );
    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));
    String accessToken = jwtUtil.generateToken(user.getEmail(), user.getRole());
    RefreshToken refreshToken = tokenService.createRefreshToken(user.getId());
    return new AuthResponse(accessToken, refreshToken.getToken());
  }

  public AuthResponse refreshToken(RefreshTokenRequest request) {
    RefreshToken refreshToken = tokenService.validateRefreshToken(request.getRefreshToken())
            .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
    User user = refreshToken.getUser();
    String accessToken = jwtUtil.generateToken(user.getEmail(), user.getRole());
    return new AuthResponse(accessToken, refreshToken.getToken());
  }

  //logout one device
  public void logout(LogoutRequest request) {
    tokenService.deleteRefreshToken(request.getRefreshToken());
    long remainingMillis = jwtUtil.getRemainingMillis(request.getAccessToken());
    if (remainingMillis > 0) {
      blackListTokenService.blackListToken(request.getAccessToken(), remainingMillis);
    }
  }

  //logout all devices
  //TODO: must user blackTokenService to blackList all access token of user
  @Transactional
  public void deleteRefreshTokenByUserId(Long userId) {
    tokenService.deleteRefreshTokenByUserId(userId);
  }
}
