package Project.com.example.onlineCourse.domain.utils.mapper.helper.user_package;

import Project.com.example.onlineCourse.application.dto.request.user_package.UserPackageRequest;
import Project.com.example.onlineCourse.application.dto.response.UserPackageResponse;
import Project.com.example.onlineCourse.domain.entity.UserPackage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserPackageMapperHelper.class)
public interface UserPackageMapper {

  @Mapping(source = "user.id", target = "userId")
  @Mapping(source = "coursePackage.id", target = "coursePackageId")
  UserPackageResponse toUserPackageResponse(UserPackage userPackage);

  @Mapping(source = "userId", target = "user.id")
  @Mapping(source = "coursePackageId", target = "coursePackage.id")
  UserPackage toUserPackage(UserPackageRequest request);
}
