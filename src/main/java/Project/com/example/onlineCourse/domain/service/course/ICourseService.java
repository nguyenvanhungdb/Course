package Project.com.example.onlineCourse.domain.service.course;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;

import java.util.List;

public interface ICourseService {

  CourseResponse getCourseById(Long id);

  CourseResponse createCourse(CourseRequest request);

  CourseResponse updateCourse(Long id, CourseRequest request);

  void deleteCourse(Long id);

  List<CourseResponse> getCourseByName(String name);

  List<CourseResponse> getAllCourses();
}
