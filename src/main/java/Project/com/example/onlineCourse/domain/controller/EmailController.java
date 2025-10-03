package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.email.EmailDto;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.email.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/email")
public class EmailController {
  private final EmailService emailService;
  private final ResponseFactory responseFactory;

  @GetMapping("/send")
  public ResponseEntity<ApiResponse<Object>> sendEmail(@Valid @RequestBody EmailDto emailDto) {
    EmailDto emailSent = emailService.sendMail(emailDto);
    return responseFactory.successResponseFactory(emailSent, "Email sent successfully", 200);
  }
}
