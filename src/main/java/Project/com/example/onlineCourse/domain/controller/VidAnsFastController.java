package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_answer_fast.VideoAnswerFastRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VidAnsFastResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoAnsFast.VidAnsFastService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-answer-fast")
public class VidAnsFastController {
  private final VidAnsFastService vidAnsFastService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidAnsFastById(@PathVariable Long id) {
    VidAnsFastResponse response = vidAnsFastService.getVidAnsFastById(id);
    return responseFactory.successResponseFactory(response, "get video answer fast by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidAnsFast(@RequestBody @Valid VideoAnswerFastRequest request) {
    VidAnsFastResponse response = vidAnsFastService.createVidAnsFast(request);
    return responseFactory.successResponseFactory(response, "create video answer fast success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidAnsFast(@PathVariable Long id, @RequestBody @Valid VideoAnswerFastRequest request) {
    VidAnsFastResponse response = vidAnsFastService.updateVidAnsFast(id, request);
    return responseFactory.successResponseFactory(response, "update video answer fast success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidAnsFast(@PathVariable Long id) {
    vidAnsFastService.deleteVidAnsFast(id);
    return responseFactory.successResponseFactory(null, "delete video answer fast success", 200);
  }

  @GetMapping("/video-question-fast/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByVideoQuestionFastId(@PathVariable Long id) {
    List<VidAnsFastResponse> responses = vidAnsFastService.getAllByVideoQuestionFastId(id);
    return responseFactory.successResponseFactory(responses, "get all video answer fast by video question fast id success", 200);
  }
}
