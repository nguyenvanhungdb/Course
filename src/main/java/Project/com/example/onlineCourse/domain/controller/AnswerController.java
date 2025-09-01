package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.answer.AnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.AnswerResponse;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.answer.AnswerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/answers")
public class AnswerController {
  private final AnswerService answerService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getAnswerById(@PathVariable Long id) {
    AnswerResponse response = answerService.getAnswerById(id);
    return responseFactory.successResponseFactory(response, "get answer by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createAnswer(@RequestBody @Valid AnswerRequest request) {
    AnswerResponse response = answerService.createAnswer(request);
    return responseFactory.successResponseFactory(response, "create answer success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateAnswer(@PathVariable Long id, @RequestBody @Valid AnswerRequest request) {
    AnswerResponse response = answerService.updateAnswer(id, request);
    return responseFactory.successResponseFactory(response, "update answer success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteAnswer(@PathVariable Long id) {
    answerService.deleteAnswer(id);
    return responseFactory.successResponseFactory(null, "delete answer success", 200);
  }

  @GetMapping("/lecture-question/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureQuestionId(@PathVariable Long id) {
    List<AnswerResponse> responses = answerService.getAllByLectureQuestionId(id);
    return responseFactory.successResponseFactory(responses, "get all answers by lecture question id success", 200);
  }

}
