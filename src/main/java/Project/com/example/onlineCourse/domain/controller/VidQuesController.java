package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_question.VidQuesRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VidQuesResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.vidQuestion.VidQuesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-questions")
public class VidQuesController {
  private final VidQuesService vidQuesService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidQues(@RequestBody @Valid VidQuesRequest request) {
    VidQuesResponse response = vidQuesService.createVidQues(request);
    return responseFactory.successResponseFactory(response, "Video question created successfully", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidQues(@PathVariable Long id, @RequestBody @Valid VidQuesRequest request) {
    VidQuesResponse response = vidQuesService.updateVidQues(id, request);
    return responseFactory.successResponseFactory(response, "Video question updated successfully", 200);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidQuesById(@PathVariable Long id) {
    VidQuesResponse response = vidQuesService.getVidQuesById(id);
    return responseFactory.successResponseFactory(response, "Video question retrieved successfully", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidQues(@PathVariable Long id) {
    vidQuesService.deleteVidQues(id);
    return responseFactory.successResponseFactory(null, "Video question deleted successfully", 204);
  }

  @GetMapping("/video-question-situation-1/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByVideoQuestionSituation1Id(@PathVariable Long id) {
    List<VidQuesResponse> responses = vidQuesService.getAllVidQuesBySituationId(id);
    return responseFactory.successResponseFactory(responses, "get all video questions by videoQuestionSituation1 id success", 200);
  }
}
