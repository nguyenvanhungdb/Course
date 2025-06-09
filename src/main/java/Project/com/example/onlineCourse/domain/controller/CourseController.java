package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.course.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/courses")
public class CourseController {
    final CourseService courseService;
    private final ResponseFactory responseFactory;

    @RequestMapping("/create")
    public ResponseEntity<ApiResponse<Object>> createCourse(@RequestBody CourseRequest req) {
        Course course = courseService.create(req);
        return responseFactory.successResponseFactory(course, "create success", HttpStatus.CREATED.value(), Optional.of(HttpStatus.CREATED.value()));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteCourse(@PathVariable Long id) {
        courseService.deleteById(id);
        return responseFactory.successResponseFactory(id, "delete course success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Object>> updateCourse(@RequestBody CourseRequest req, @PathVariable Long id) {
        Course course = courseService.updateById(id, req);
        return responseFactory.successResponseFactory(course, "update course success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<Object>> getAllCourse() {
        List<Course> courses = courseService.getAllCourse();
        return responseFactory.successResponseFactory(courses, "get all courses success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByAuthorId/{id}")
    public ResponseEntity<ApiResponse<Object>> getCourseByAuthorId(@PathVariable Long id) {
        List<Course> courses = courseService.getCourseByAuthorId(id);
        return responseFactory.successResponseFactory(courses, "get courses by author success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

//    @GetMapping("/getByUsername/{name}")
//    public ResponseEntity<ApiResponse<Object>> getByUsername(@PathVariable("name") String name) {
//        List<Course> courses = courseService.getByUsername(name);
//        return responseFactory.successResponseFactory(courses, "get courses by username success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//    }

    @GetMapping("/getByCourseId/{id}")
    public ResponseEntity<ApiResponse<Object>> getCourseById(@PathVariable Long id) {
        Course course = courseService.getByCourseId(id);
        return responseFactory.successResponseFactory(course, "get course by id success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByCourseName/{name}")
    public ResponseEntity<ApiResponse<Object>> getByCourseName(@PathVariable String name) {
        List<Course> courses = courseService.getCourseByCourseName(name);
        return responseFactory.successResponseFactory(courses, "get course by name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Object>> getCourseByIdAndName(@RequestParam(required = false) Long id, @RequestParam(required = false) String name) {
        List<Course> courses = courseService.getByIdOrName(id, name);
        return responseFactory.successResponseFactory(courses, "get course by id or name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByDescription")
    public ResponseEntity<ApiResponse<Object>> getCourseByDescription(@RequestParam String description) {
        List<Course> courses = courseService.getCourseByCourseDescription(description);
        return responseFactory.successResponseFactory(courses, "get course by description success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }


    @GetMapping("/getByCourseType")
    public ResponseEntity<ApiResponse<Object>> getCourseByType(@RequestParam String courseType) {
        List<Course> courses = courseService.getCourseByCourseType(courseType);
        return responseFactory.successResponseFactory(courses, "get course by type success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByRating")
    public ResponseEntity<ApiResponse<Object>> getCourseByRating(@RequestParam double averageRating) {
        List<Course> courses = courseService.getCourseByCourseRating(averageRating);
        return responseFactory.successResponseFactory(courses, "get course by rating success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByAuthorName")
    public ResponseEntity<ApiResponse<Object>> getCourseByAuthorName(@RequestParam String name) {
        List<Course> courses = courseService.getCourseByAuthorName(name);
        return responseFactory.successResponseFactory(courses, "get course by author name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByAuthorIdOrAuthorName")
    public ResponseEntity<ApiResponse<Object>> getCourseByAuthorIdOrAuthorName(@RequestParam(required = false) Long id, @RequestParam(required = false) String name){
        List<Course> courses = courseService.findCourseByAuthorsIdOrNameContainingIgnoreCase(id, name);
        return responseFactory.successResponseFactory(courses, "get course by author id or name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByTagName")
    public ResponseEntity<ApiResponse<Object>> getCourseByTagName(@RequestParam String name) {
        List<Course> courses = courseService.getCourseByTagName(name);
        return responseFactory.successResponseFactory(courses, "get course by tag name success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @PostMapping("/updateAllVariables/{id}")
    public ResponseEntity<ApiResponse<Object>> updateCourseAllVariablesById(@PathVariable Long id, @RequestBody Course request) {
        Course course = courseService.updateCourseAllVariablesById(id, request);
        return responseFactory.successResponseFactory(course, "update course success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }
}
