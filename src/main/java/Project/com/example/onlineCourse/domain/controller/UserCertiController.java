package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.user_certificate.UserCertiRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.UserCertiResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.user_certificate.UserCertiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-certificates")
public class UserCertiController {
  private final UserCertiService userCertiService;
  private final ResponseFactory responseFactory;

  @PostMapping("/add-user")
  public ResponseEntity<ApiResponse<Object>> addUserToCertificate(@Valid @RequestBody UserCertiRequest request) {
    UserCertiResponse response = userCertiService.addUserToCertificate(request);
    return responseFactory.successResponseFactory(response, "add user to certificate success", 200);
  }
}
