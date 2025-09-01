package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.course.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/courses")
public class CourseController {
  private final ResponseFactory responseFactory;
  private final CourseService courseService;


  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getCourseById(@PathVariable Long id) {
    CourseResponse response = courseService.getCourseById(id);
    return responseFactory.successResponseFactory(response, "get course by id success", 200);
  }

  @GetMapping("")
  public ResponseEntity<ApiResponse<Object>> getAllCourses() {
    List<CourseResponse> responses = courseService.getAllCourses();
    return responseFactory.successResponseFactory(responses, "get all courses success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createCourse(@RequestBody @Valid CourseRequest request) {
    CourseResponse response = courseService.createCourse(request);
    return responseFactory.successResponseFactory(response, "create course success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateCourse(@PathVariable Long id, @RequestBody @Valid CourseRequest request) {
    CourseResponse response = courseService.updateCourse(id, request);
    return responseFactory.successResponseFactory(response, "update course success", 200);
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
}
