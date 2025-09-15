package Project.com.example.onlineCourse.domain.service.course;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.Author;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CoursesAuthors;
import Project.com.example.onlineCourse.domain.repository.CourseRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course.CourseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService implements ICourseService {
  private final CourseRepository courseRepository;
  private final CourseMapper courseMapper;

  @Override
  public CourseResponse getCourseById(Long id) {
    Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    return courseMapper.toCourseResponse(course);
  }

  @Override
  public CourseResponse createCourse(CourseRequest request) {
    Course course = courseMapper.toCourse(request);
    course.setCreatedAt(LocalDateTime.now());
    course.setUpdatedAt(LocalDateTime.now());

    Author author = new Author();
    CoursesAuthors ca = new CoursesAuthors();
    ca.setCourse(course);
    ca.setAuthor(author);
    return courseMapper.toCourseResponse(courseRepository.save(course));
  }

  @Override
  public CourseResponse updateCourse(Long id, CourseRequest request) {
    Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    Author author = new Author();
    CoursesAuthors ca = new CoursesAuthors();
    ca.setCourse(course);
    ca.setAuthor(author);
    courseMapper.updateCourseFromRequest(request, course);
    return courseMapper.toCourseResponse(courseRepository.save(course));
  }

  @Override
  public void deleteCourse(Long id) {
    Course course = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    courseRepository.delete(course);
  }

  @Override
  public List<CourseResponse> getCourseByName(String name) {
    List<Course> courses = courseRepository.findByNameContainingIgnoreCase(name);
    return courseMapper.toCourseResponseList(courses);
  }

  @Override
  public List<CourseResponse> getAllCourses() {
    List<Course> courses = courseRepository.findAll();
    return courseMapper.toCourseResponseList(courses);
  }
}
