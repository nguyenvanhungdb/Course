package Project.com.example.onlineCourse.domain.utils.mapper.helper.course_package;

import Project.com.example.onlineCourse.application.dto.request.course_package.CoursePackageRequest;
import Project.com.example.onlineCourse.application.dto.response.CoursePackageResponse;
import Project.com.example.onlineCourse.domain.entity.CoursePackage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = CoursePackageMapperHelper.class)
public interface CoursePackageMapper {

  CoursePackageResponse toPackageResponse(CoursePackage coursePackage);

  @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
  CoursePackage toPackage(CoursePackageRequest request);

  void updatePackageFromRequest(CoursePackageRequest request, @MappingTarget CoursePackage coursePackage);
}
