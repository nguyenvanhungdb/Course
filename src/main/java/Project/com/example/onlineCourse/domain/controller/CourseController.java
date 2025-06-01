package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.course.CourseRequest;
import Project.com.example.onlineCourse.application.dto.response.course.ApiResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.course.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static Project.com.example.onlineCourse.domain.enums.ApiStatus.FAILED;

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
    public ResponseEntity<ApiResponse<Object>> getAllCourse(){
        List<Course> courses = courseService.getAllCourse();
        return responseFactory.successResponseFactory(courses, "get all courses success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

    @GetMapping("/getByAuthorId/{id}")
    public ResponseEntity<ApiResponse<Object>> getCourseByUserId(@PathVariable Long id){
        List<Course> courses = courseService.getByUserId(id);
        return responseFactory.successResponseFactory(courses, "get courses by author success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
    }

//    @GetMapping("/getByUsername/{name}")
//    public ResponseEntity<ApiResponse<List<Course>>> getByUsername(@PathVariable("name") String name) {
//        try {
//            List<Course> courses = courseService.getByUsername(name);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/getByCourseId/{id}")
//    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
//        try {
//            Course course = courseService.getByCourseId(id);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", course));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/getByCourseName/{name}")
//    public ResponseEntity<ApiResponse<List<Course>>> getByCourseName(@PathVariable String name) {
//        try {
//            List<Course> courses = courseService.getCourseByCourseName(name);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/search")
//    public ResponseEntity<ApiResponse<List<Course>>> getCourseByIdAndName(@RequestParam(required = false) Long id, @RequestParam(required = false) String name) {
//        try {
//            List<Course> courses = courseService.getByIdOrName(id, name);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/getByDescription")
//    public ResponseEntity<ApiResponse<List<Course>>> getCourseByDescription(@RequestParam String description) {
//        try {
//            List<Course> courses = courseService.getCourseByCourseDescription(description);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/getByCourseType")
//    public ResponseEntity<ApiResponse<List<Course>>> getCourseByType(@RequestParam String courseType) {
//        try {
//            List<Course> courses = courseService.getCourseByCourseType(courseType);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/getByRating")
//    public ResponseEntity<ApiResponse<List<Course>>> getCourseByRating(@RequestParam double averageRating) {
//        try {
//            List<Course> courses = courseService.getCourseByCourseRating(averageRating);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/getByAuthorId/{id}")
//    public ResponseEntity<ApiResponse<List<Course>>> getCourseByAuthorId(@PathVariable Long id) {
//        try {
//            List<Course> courses = courseService.getCourseByAuthorId(id);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }
//
//    @GetMapping("/getByAuthorName")
//    public ResponseEntity<ApiResponse<List<Course>>> getCourseByAuthorName(@RequestParam String name) {
//        try {
//            List<Course> courses = courseService.getCourseByAuthorName(name);
//            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
//        }
//    }

}
