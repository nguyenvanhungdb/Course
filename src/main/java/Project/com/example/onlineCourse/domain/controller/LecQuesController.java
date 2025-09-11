package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.lecture_question.LecQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.LecQuesResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.lecQuesion.LecQuesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/lecture-questions")
public class LecQuesController {
  private final LecQuesService lecQuesService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getLecQuesById(@PathVariable Long id) {
    LecQuesResponse lecQuesResponse = lecQuesService.getLecQuesById(id);
    return responseFactory.successResponseFactory(lecQuesResponse, "get lecture question by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createLecQues(@RequestBody @Valid LecQuesRequest request) {
    LecQuesResponse lecQuesResponse = lecQuesService.createLecQues(request);
    return responseFactory.successResponseFactory(lecQuesResponse, "create lecture question success", 201);
  }

  @PostMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateLecQues(@PathVariable Long id, @RequestBody @Valid LecQuesRequest request) {
    LecQuesResponse lecQuesResponse = lecQuesService.updateLecQues(id, request);
    return responseFactory.successResponseFactory(lecQuesResponse, "update lecture question success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteLecQues(@PathVariable Long id) {
    lecQuesService.deleteLecQues(id);
    return responseFactory.successResponseFactory(null, "delete lecture question success", 204);
  }

  @GetMapping("/section/{sectionId}")
  public ResponseEntity<ApiResponse<Object>> getAllLecQuesBySectionId(@PathVariable Long sectionId) {
    List<LecQuesResponse> lecQuesResponse = lecQuesService.getAllLecQuesBySectionId(sectionId);
    return responseFactory.successResponseFactory(lecQuesResponse, "get all lecture questions by section id success", 200);
  }

  @GetMapping("/course/{courseId}")
  public ResponseEntity<ApiResponse<Object>> getAllLecQuesByCourseId(@PathVariable Long courseId) {
    List<LecQuesResponse> lecQuesResponses = lecQuesService.getAllLecQuesByCourseId(courseId);
    return responseFactory.successResponseFactory(lecQuesResponses, "get all lecture questions by course id success", 200);
  }
}
