package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.domain.enums.ApiStatus;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.response.ApiResponse;
import Project.com.example.onlineCourse.domain.service.course.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static Project.com.example.onlineCourse.domain.enums.ApiStatus.FAILED;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/courses")
public class CourseController {
     final CourseService courseService;

    @RequestMapping("/create")
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course req) {
        try {
            Course course = courseService.create(req);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.CREATED,"create success",course));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(ApiStatus.FAILED,e.getMessage(),null));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable Long id) {
        try {
            courseService.deleteById(id);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS,"delete success",null));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(FAILED,e.getMessage(),null));
        }
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@RequestBody Course req, @PathVariable Long id) {
        try {
            Course course = courseService.updateById(id, req);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS,"update success",course));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(FAILED,e.getMessage(),null));
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(){
        try {
            List<Course> courses = courseService.getAllCourse();
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS,"get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(FAILED, e.getMessage(), null));
        }
    }

    @GetMapping("/getByUserId/{id}")
    public ResponseEntity<ApiResponse<List<Course>>> getCourseByUserId(@PathVariable Long id){
        try {
            List<Course> courses = courseService.getByUserId(id);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS,"get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(FAILED, e.getMessage(), null));
        }
    }

    @GetMapping("/getByUsername/{name}")
    public ResponseEntity<ApiResponse<List<Course>>> getByUsername(@PathVariable("name") String name) {
        try {
            List<Course> courses = courseService.getByUsername(name);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/getByCourseId/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
        try {
            Course course = courseService.getByCourseId(id);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", course));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/getByCourseName/{name}")
    public ResponseEntity<ApiResponse<List<Course>>> getByCourseName(@PathVariable String name) {
        try {
            List<Course> courses = courseService.getCourseByCourseName(name);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Course>>> getCourseByIdAndName(@RequestParam(required = false) Long id, @RequestParam(required = false) String name) {
        try {
            List<Course> courses = courseService.getByIdOrName(id, name);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/getByDescription")
    public ResponseEntity<ApiResponse<List<Course>>> getCourseByDescription(@RequestParam String description) {
        try {
            List<Course> courses = courseService.getCourseByCourseDescription(description);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/getByCourseType")
    public ResponseEntity<ApiResponse<List<Course>>> getCourseByType(@RequestParam String courseType) {
        try {
            List<Course> courses = courseService.getCourseByCourseType(courseType);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/getByRating")
    public ResponseEntity<ApiResponse<List<Course>>> getCourseByRating(@RequestParam double averageRating) {
        try {
            List<Course> courses = courseService.getCourseByCourseRating(averageRating);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/getByAuthorId/{id}")
    public ResponseEntity<ApiResponse<List<Course>>> getCourseByAuthorId(@PathVariable Long id) {
        try {
            List<Course> courses = courseService.getCourseByAuthorId(id);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

    @GetMapping("/getByAuthorName")
    public ResponseEntity<ApiResponse<List<Course>>> getCourseByAuthorName(@RequestParam String name) {
        try {
            List<Course> courses = courseService.getCourseByAuthorName(name);
            return ResponseEntity.ok(new ApiResponse<>(ApiStatus.SUCCESS, "get all success", courses));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(ApiStatus.NOT_FOUND, e.getMessage(), null));
        }
    }

}
