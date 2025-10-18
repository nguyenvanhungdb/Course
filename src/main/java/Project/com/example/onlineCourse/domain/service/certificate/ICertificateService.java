package Project.com.example.onlineCourse.domain.service.certificate;

import Project.com.example.onlineCourse.application.dto.request.certificate.CertiRequest;
import Project.com.example.onlineCourse.application.dto.response.CertiResponse;

public interface ICertificateService {
  CertiResponse createCertificate(CertiRequest request);

  CertiResponse updateCertificate(CertiRequest request, Long id);

  CertiResponse getCertificateById(Long id);

  void deleteCertificate(Long id);

}
