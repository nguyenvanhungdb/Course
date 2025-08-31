package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_answer.VideoAnswerRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswerResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoAnswer.VidAnswerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-answers")
public class VidAnswerController {
  private final VidAnswerService vidAnswerService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidAnswerById(@PathVariable Long id) {
    VideoAnswerResponse reponse = vidAnswerService.getVideoAnswerById(id);
    return responseFactory.successResponseFactory(reponse, "get video answer by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidAnswer(@RequestBody @Valid VideoAnswerRequest request) {
    VideoAnswerResponse reponse = vidAnswerService.createVideoAnswer(request);
    return responseFactory.successResponseFactory(reponse, "create video answer success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidAnswer(@PathVariable Long id, @RequestBody @Valid VideoAnswerRequest request) {
    VideoAnswerResponse reponse = vidAnswerService.updateVideoAnswer(id, request);
    return responseFactory.successResponseFactory(reponse, "update video answer success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidAnswer(@PathVariable Long id) {
    vidAnswerService.deleteVideoAnswer(id);
    return responseFactory.successResponseFactory(null, "delete video answer success", 204);
  }

  @GetMapping("/video-question-situation/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByVideoQuestionSituationId(@PathVariable Long id) {
    List<VideoAnswerResponse> responses = vidAnswerService.getAllByVideoQuestionSituationId(id);
    return responseFactory.successResponseFactory(responses, "get all video answers by video question situation 1 id success", 200);
  }
}
