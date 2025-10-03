package Project.com.example.onlineCourse.domain.service.course;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.request.course.RegisterCourseRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import jakarta.transaction.Transactional;

import java.util.List;

public interface ICourseService {

  //  thêm transactional để quản lý việc lỗi ở bất cứ step nào sẽ rollback data ở DB
  @Transactional
  Course create(CourseRequest courseRequest);

  @Transactional
  void deleteById(Long id);

  Course updateById(Long id, CourseRequest courseRequest);

  List<Course> getAllCourse();

  CourseResponse getCourseById(Long id);

  CourseResponse createCourse(CourseRequest request);

  CourseResponse updateCourse(Long id, CourseRequest request);

  void deleteCourse(Long id);

  List<CourseResponse> getCourseByName(String name);

  List<CourseResponse> getAllCourses();

  void registerCourse(RegisterCourseRequest request);
}
