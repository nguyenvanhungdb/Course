package Project.com.example.onlineCourse.domain.utils.mapper.helper.user_certificate;

import Project.com.example.onlineCourse.application.dto.request.user_certificate.UserCertiRequest;
import Project.com.example.onlineCourse.application.dto.response.UserCertiResponse;
import Project.com.example.onlineCourse.domain.entity.UserCertificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserCertiMapperHelper.class})
public interface UserCertiMapper {

  @Mapping(source = "certificateId", target = "certificate", qualifiedByName = "toCertificate")
  @Mapping(source = "userId", target = "user", qualifiedByName = "toUser")
  @Mapping(target = "issuedAt", expression = "java(java.time.LocalDateTime.now())")
  UserCertificate toUserCertificate(UserCertiRequest request);

  @Mapping(source = "certificate.id", target = "certificateId")
  @Mapping(source = "user.id", target = "userId")
  UserCertiResponse toUserCertiResponse(UserCertificate certificate);

}
