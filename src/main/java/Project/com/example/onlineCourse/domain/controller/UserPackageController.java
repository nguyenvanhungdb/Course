package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.user_package.UserPackageRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.UserPackageResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.user_package.UserPackageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/user-packages")
public class UserPackageController {
  private final UserPackageService userPackageService;
  private final ResponseFactory responseFactory;

  @PostMapping("/add")
  public ResponseEntity<ApiResponse<Object>> addUserAndPackage(@RequestBody @Valid UserPackageRequest request) {
    UserPackageResponse reponse = userPackageService.addUserAndPackage(request);
    return responseFactory.successResponseFactory(reponse, "add user and package success", 200);
  }
}
