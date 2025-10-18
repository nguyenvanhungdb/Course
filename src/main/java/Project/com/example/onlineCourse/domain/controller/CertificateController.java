package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.certificate.CertiRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CertiResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.certificate.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/certificates")
public class CertificateController {
  private final CertificateService certificateService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createCertificate(@RequestBody @Valid CertiRequest request) {
    CertiResponse response = certificateService.createCertificate(request);
    return responseFactory.successResponseFactory(response, "create certificate success", 201);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getCertificateById(@PathVariable Long id) {
    CertiResponse response = certificateService.getCertificateById(id);
    return responseFactory.successResponseFactory(response, "get certificate by id success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteCertificate(@PathVariable Long id) {
    certificateService.deleteCertificate(id);
    return responseFactory.successResponseFactory(null, "delete certificate success", 200);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateCertificate(@RequestBody @Valid CertiRequest request, @PathVariable Long id) {
    CertiResponse response = certificateService.updateCertificate(request, id);
    return responseFactory.successResponseFactory(response, "update certificate success", 200);
  }
}
