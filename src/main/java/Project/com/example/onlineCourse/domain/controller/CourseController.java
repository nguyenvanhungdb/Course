package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CourseResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.course.CourseService;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.CourseMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/courses")
public class CourseController {
  final CourseService courseService;
  private final ResponseFactory responseFactory;
  private final CourseMapper courseMapper;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createCourse(@RequestBody CourseRequest req) {
    Course course = courseService.create(req);
    CourseResponse courseResponse = courseMapper.toCourseResponse(course);
    return responseFactory.successResponseFactory(courseResponse, "create success", HttpStatus.CREATED.value(), Optional.of(HttpStatus.CREATED.value()));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteCourse(@PathVariable Long id) {
    courseService.deleteById(id);
    return responseFactory.successResponseFactory(id, "delete course success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateCourse(@RequestBody CourseRequest req, @PathVariable Long id) {
    Course course = courseService.updateById(id, req);
    return responseFactory.successResponseFactory(course, "update course success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @GetMapping("")
  public ResponseEntity<ApiResponse<Object>> getAllCourse() {
    List<Course> courses = courseService.getAllCourse();
    return responseFactory.successResponseFactory(courses, "get all courses success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @GetMapping("by-author/{id}")
  public ResponseEntity<ApiResponse<Object>> getCourseByAuthorId(@PathVariable Long id) {
    Set<CourseResponse> courseResponses = courseService.getCourseByAuthorId(id).stream().map((course) -> {
      return courseMapper.toCourseResponse(course);
    }).collect(Collectors.toSet());
    return responseFactory.successResponseFactory(courseResponses, "get courses by author success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

//    @GetMapping("/getByUsername/{name}")
//    public ResponseEntity<ApiResponse<Object>> getByUsername(@PathVariable("name") String name) {
//        List<Course> courses = courseService.getByUsername(name);
//        return responseFactory.successResponseFactory(courses, "get courses by username success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//    }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getCourseById(@PathVariable Long id) {
    Course course = courseService.getByCourseId(id);
    return responseFactory.successResponseFactory(course, "get course by id success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @GetMapping("/search")
  public ResponseEntity<ApiResponse<Object>> searchCourses(@RequestParam(required = false) Long id, @RequestParam(required = false) String name) {
    List<Course> courses = courseService.getByIdOrName(id, name);
    return responseFactory.successResponseFactory(courses, "get course by id or name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @GetMapping("/getByDescription")
  public ResponseEntity<ApiResponse<Object>> getCourseByDescription(@RequestParam String description) {
    List<Course> courses = courseService.getCourseByCourseDescription(description);
    return responseFactory.successResponseFactory(courses, "get course by description success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }


//  @GetMapping("/getByCourseType")
//  public ResponseEntity<ApiResponse<Object>> getCourseByType(@RequestParam String courseType) {
//    List<Course> courses = courseService.getCourseByCourseType(courseType);
//    return responseFactory.successResponseFactory(courses, "get course by type success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }

  //  @GetMapping("/getByRating")
//  public ResponseEntity<ApiResponse<Object>> getCourseByRating(@RequestParam double averageRating) {
//    List<Course> courses = courseService.getCourseByCourseRating(averageRating);
//    return responseFactory.successResponseFactory(courses, "get course by rating success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
//
//  @GetMapping("/getByAuthorName")
//  public ResponseEntity<ApiResponse<Object>> getCourseByAuthorName(@RequestParam String name) {
//    List<Course> courses = courseService.getCourseByAuthorName(name);
//    return responseFactory.successResponseFactory(courses, "get course by author name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
//
//  @GetMapping("")
//  public ResponseEntity<ApiResponse<Object>> getCourseByAuthorIdOrAuthorName(@RequestParam(required = false) Long authorId, @RequestParam(required = false) String name) {
//    List<Course> courses = courseService.findCourseByAuthorsIdOrNameContainingIgnoreCase(authorId, name);
//    return responseFactory.successResponseFactory(courses, "get course by author id or name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
//
//  @GetMapping("/getByTagName")
//  public ResponseEntity<ApiResponse<Object>> getCourseByTagName(@RequestParam String name) {
//    List<Course> courses = courseService.getCourseByTagName(name);
//    return responseFactory.successResponseFactory(courses, "get course by tag name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
//
//  @PostMapping("/updateAllVariables/{id}")
//  public ResponseEntity<ApiResponse<Object>> updateCourseAllVariablesById(@PathVariable Long id, @RequestBody Course request) {
//    Course course = courseService.updateCourseAllVariablesById(id, request);
//    return responseFactory.successResponseFactory(course, "update course success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
}


//TODO: Review and update the API paths in your CourseController to follow RESTful API conventions.
/*
*
* To review and update the API paths in your CourseController to follow RESTful API conventions, here are the main recommendations:
RESTful API Path Conventions:
Use nouns for resources, not verbs.
Use plural resource names.
Use HTTP methods to indicate actions (GET, POST, PUT, DELETE).
Avoid using action words like "get", "create", "update" in the path.
Use query parameters for filtering/searching.
Suggested Changes:
/create → POST /courses
/delete/{id} → DELETE /courses/{id}
/update/{id} → PUT /courses/{id}
/getAll → GET /courses
/getByAuthorId/{id} → GET /courses?authorId={id}
/getByCourseId/{id} → GET /courses/{id}
/getByCourseName/{name} → GET /courses?name={name}
/search → GET /courses/search or just use query params on /courses
/getByDescription → GET /courses?description={description}
/getByRating → GET /courses?averageRating={averageRating}
/getByAuthorIdOrAuthorName → GET /courses?authorId={id}&authorName={name}
/getByTagName → GET /courses?tagId={tagId}
/updateAllVariables/{id} → PUT /courses/{id}/all-variables
*
* */