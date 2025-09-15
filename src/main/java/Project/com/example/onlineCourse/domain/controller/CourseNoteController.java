package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.course_note.CourseNoteRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CourseNoteResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.courseNote.CourseNoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/course-notes")
public class CourseNoteController {
  private final CourseNoteService courseNoteService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createCourseNote(@RequestBody @Valid CourseNoteRequest request) {
    CourseNoteResponse response = courseNoteService.createCourseNote(request);
    return responseFactory.successResponseFactory(response, "create course note success", 201);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getCourseNoteById(@PathVariable Long id) {
    CourseNoteResponse response = courseNoteService.getCourseNoteById(id);
    return responseFactory.successResponseFactory(response, "get course note by id success", 200);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateCourseNote(@PathVariable Long id, @RequestBody @Valid CourseNoteRequest request) {
    CourseNoteResponse response = courseNoteService.updateCourseNote(id, request);
    return responseFactory.successResponseFactory(response, "update course note success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteCourseNote(@PathVariable Long id) {
    courseNoteService.deleteCourseNote(id);
    return responseFactory.successResponseFactory(null, "delete course note success", 200);
  }
  

}
