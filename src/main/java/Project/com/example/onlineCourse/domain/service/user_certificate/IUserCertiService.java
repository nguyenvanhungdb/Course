package Project.com.example.onlineCourse.domain.service.user_certificate;

import Project.com.example.onlineCourse.application.dto.request.user_certificate.UserCertiRequest;
import Project.com.example.onlineCourse.application.dto.response.UserCertiResponse;

public interface IUserCertiService {
  UserCertiResponse addUserToCertificate(UserCertiRequest request);
}
