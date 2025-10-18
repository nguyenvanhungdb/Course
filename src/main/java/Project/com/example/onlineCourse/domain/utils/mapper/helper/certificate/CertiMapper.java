package Project.com.example.onlineCourse.domain.utils.mapper.helper.certificate;

import Project.com.example.onlineCourse.application.dto.request.certificate.CertiRequest;
import Project.com.example.onlineCourse.application.dto.response.CertiResponse;
import Project.com.example.onlineCourse.domain.entity.Certificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = CertiMapperHelper.class)
public interface CertiMapper {

  @Mapping(source = "courseId", target = "course.id")
  Certificate toCertificate(CertiRequest request);

  @Mapping(source = "course.id", target = "courseId")
  CertiResponse toCertiResponse(Certificate certificate);

  void updateCertificateFromRequest(CertiRequest request, @MappingTarget Certificate certificate);
}
