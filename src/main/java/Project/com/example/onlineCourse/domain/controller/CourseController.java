package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.request.course.RegisterCourseRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.course.CourseService;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course.CourseMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/courses")
public class CourseController {
  private final CourseService courseService;
  private final ResponseFactory responseFactory;
  private final CourseMapper courseMapper;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createCourse(@RequestBody CourseRequest req) {
    Course course = courseService.create(req);
    CourseResponse courseResponse = courseMapper.toCourseResponse(course);
    return responseFactory.successResponseFactory(courseResponse, "create success", HttpStatus.CREATED.value());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteCourse(@PathVariable Long id) {
    courseService.deleteCourse(id);
    return responseFactory.successResponseFactory(null, "delete course success", 204);
  }

  @GetMapping("/search")
  public ResponseEntity<ApiResponse<Object>> searchCourse(@RequestParam String name) {
    List<CourseResponse> responses = courseService.getCourseByName(name);
    return responseFactory.successResponseFactory(responses, "search course by name success", 200);
  }

  @PostMapping("/register")
  public ResponseEntity<ApiResponse<Object>> registerCourse(@Valid @RequestBody RegisterCourseRequest request) {
    courseService.registerCourse(request);
    return responseFactory.successResponseFactory(null, "register course success", 200);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getCourseById(@PathVariable Long id) {
    CourseResponse responses = courseService.getCourseById(id);
    return responseFactory.successResponseFactory(responses, "get all courses success", 200);
  }
}
