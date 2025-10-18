package Project.com.example.onlineCourse.domain.service.course_package;

import Project.com.example.onlineCourse.application.dto.request.course_package.CoursePackageRequest;
import Project.com.example.onlineCourse.application.dto.response.CoursePackageResponse;
import Project.com.example.onlineCourse.domain.entity.CoursePackage;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CoursePackageRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course_package.CoursePackageMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CoursePackageService implements ICoursePackageService {
  private final CoursePackageRepository coursePackageRepository;
  private final CoursePackageMapper coursePackageMapper;

  @Override
  public CoursePackageResponse createPackage(CoursePackageRequest request) {
    CoursePackage cp = coursePackageMapper.toPackage(request);
    return coursePackageMapper.toPackageResponse(coursePackageRepository.save(cp));
  }

  @Override
  public CoursePackageResponse updatePackage(Long id, CoursePackageRequest request) {
    CoursePackage cp = coursePackageRepository
            .findById(id).orElseThrow(() -> new NotFoundException("Package not found"));
    coursePackageMapper.updatePackageFromRequest(request, cp);
    return coursePackageMapper.toPackageResponse(coursePackageRepository.save(cp));
  }

  @Override
  public void deletePackage(Long id) {
    CoursePackage cp = coursePackageRepository
            .findById(id).orElseThrow(() -> new NotFoundException("Package not found"));
    coursePackageRepository.delete(cp);
  }

  @Override
  public CoursePackageResponse getPackageById(Long id) {
    CoursePackage cp = coursePackageRepository
            .findById(id).orElseThrow(() -> new NotFoundException("Package not found"));
    return coursePackageMapper.toPackageResponse(cp);
  }
}
