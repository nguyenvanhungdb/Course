package Project.com.example.onlineCourse.domain.service.certificate;

import Project.com.example.onlineCourse.application.dto.request.certificate.CertiRequest;
import Project.com.example.onlineCourse.application.dto.response.CertiResponse;
import Project.com.example.onlineCourse.domain.entity.Certificate;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CertificateRepository;
import Project.com.example.onlineCourse.domain.repository.CourseRepository;
import Project.com.example.onlineCourse.domain.repository.UserCertiRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.certificate.CertiMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CertificateService implements ICertificateService {
  private final CertificateRepository certificateRepository;
  private final CertiMapper certiMapper;
  private final UserCertiRepository userCertiRepository;
  private final CourseRepository courseRepository;

  @Transactional
  @Override
  public CertiResponse createCertificate(CertiRequest request) {
    Certificate cer = certiMapper.toCertificate(request);
    cer.setCreatedAt(LocalDateTime.now());
    cer.setUpdatedAt(LocalDateTime.now());
    return certiMapper.toCertiResponse(certificateRepository.save(cer));
  }

  @Transactional
  @Override
  public CertiResponse updateCertificate(CertiRequest request, Long id) {
    Certificate cer = certificateRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Certificate not found by id:" + id));
    certiMapper.updateCertificateFromRequest(request, cer);
    return certiMapper.toCertiResponse(certificateRepository.save(cer));
  }

  @Override
  public CertiResponse getCertificateById(Long id) {
    Certificate cer = certificateRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Certificate not found by id:" + id));
    return certiMapper.toCertiResponse(cer);
  }

  @Transactional
  @Override
  public void deleteCertificate(Long id) {
    Certificate cer = certificateRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Certificate not found by id:" + id));
    if (cer.getCourse() != null) {
      cer.getCourse().setCertificate(null);
      courseRepository.save(cer.getCourse());
    }
    certificateRepository.delete(cer);
  }
}
