package Project.com.example.onlineCourse.domain.utils.mapper.helper.user_certificate;

import Project.com.example.onlineCourse.domain.entity.Certificate;
import Project.com.example.onlineCourse.domain.entity.User;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class UserCertiMapperHelper {

  @Named("toUser")
  public User toUser(Long userId) {
    if (userId == null) {
      return null;
    }
    User user = new User();
    user.setId(userId);
    return user;
  }

  @Named("toCertificate")
  public Certificate toCertificate(Long certificateId) {
    if (certificateId == null) {
      return null;
    }
    Certificate certificate = new Certificate();
    certificate.setId(certificateId);
    return certificate;
  }
}
