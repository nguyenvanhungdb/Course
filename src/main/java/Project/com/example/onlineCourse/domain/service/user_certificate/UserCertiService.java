package Project.com.example.onlineCourse.domain.service.user_certificate;

import Project.com.example.onlineCourse.application.dto.request.user_certificate.UserCertiRequest;
import Project.com.example.onlineCourse.application.dto.response.UserCertiResponse;
import Project.com.example.onlineCourse.domain.entity.UserCertificate;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CertificateRepository;
import Project.com.example.onlineCourse.domain.repository.UserCertiRepository;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.user_certificate.UserCertiMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserCertiService implements IUserCertiService {
  private final CertificateRepository certificateRepository;
  private final UserRepository userRepository;
  private final UserCertiRepository userCertiRepository;
  private final UserCertiMapper userCertiMapper;

  @Override
  public UserCertiResponse addUserToCertificate(UserCertiRequest request) {
    certificateRepository.findById(request.getCertificateId())
            .orElseThrow(() -> new NotFoundException("Certificate not found by id:" + request.getCertificateId()));
    userRepository.findById(request.getUserId())
            .orElseThrow(() -> new NotFoundException("User not found by id:" + request.getUserId()));
    UserCertificate userCertificate = userCertiMapper.toUserCertificate(request);
    userCertiRepository.save(userCertificate);
    return userCertiMapper.toUserCertiResponse(userCertificate);
  }

//  @PutMapping("/add-user")
//  public ResponseEntity<ApiResponse<Object>> addUserToCertificate(@RequestParam Long certificateId, @RequestParam Long userId) {
//    UserCertificate response = certificateService.addUserToCertificate(certificateId, userId);
//    return responseFactory.successResponseFactory(response, "add user to certificate success", 200);
//  }
}
