package Project.com.example.onlineCourse.domain.auth.controller;

import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.auth.dto.AuthResponse;
import Project.com.example.onlineCourse.domain.auth.dto.LoginRequest;
import Project.com.example.onlineCourse.domain.auth.dto.LogoutRequest;
import Project.com.example.onlineCourse.domain.auth.dto.RefreshTokenRequest;
import Project.com.example.onlineCourse.domain.auth.service.AuthService;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/auth")
public class AuthController {
  private final ResponseFactory responseFactory;
  private final AuthService authService;

  @PostMapping("/login")
  public ResponseEntity<ApiResponse<Object>> login(@RequestBody LoginRequest loginRequest) {
    AuthResponse authResponse = authService.login(loginRequest);
    return responseFactory.successResponseFactory(authResponse, "Login successful", 200);
  }

  @PostMapping("/refresh-token")
  public ResponseEntity<ApiResponse<Object>> refreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest) {
    AuthResponse authResponse = authService.refreshToken(refreshTokenRequest);
    return responseFactory.successResponseFactory(authResponse, "Refresh token successful", 200);
  }

  @PostMapping("/logout")
  public ResponseEntity<ApiResponse<Object>> logout(@RequestBody LogoutRequest request) {
    authService.logout(request);
    return responseFactory.successResponseFactory(null, "Logout successful", 200);
  }

  @DeleteMapping("/refresh-token/{userId}")
  public ResponseEntity<ApiResponse<Object>> deleteRefreshTokenByUserId(@PathVariable Long userId) {
    authService.deleteRefreshTokenByUserId(userId);
    return responseFactory.successResponseFactory(null, "Delete refresh token by user id successful", 200);
  }
}
