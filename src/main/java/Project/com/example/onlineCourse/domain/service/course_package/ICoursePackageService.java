package Project.com.example.onlineCourse.domain.service.course_package;

import Project.com.example.onlineCourse.application.dto.request.course_package.CoursePackageRequest;
import Project.com.example.onlineCourse.application.dto.response.CoursePackageResponse;

public interface ICoursePackageService {
  CoursePackageResponse createPackage(CoursePackageRequest request);

  CoursePackageResponse updatePackage(Long id, CoursePackageRequest request);

  void deletePackage(Long id);

  CoursePackageResponse getPackageById(Long id);
}
