package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_answer_1.VideoAnswer1Request;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer1Response;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoAnswer1.VidAnswer1Service;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-answers-1")
public class VidAnswer1Controller {
  private final VidAnswer1Service vidAnswer1Service;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidAnswer1ById(@PathVariable Long id) {
    VideoAnswer1Response reponse = vidAnswer1Service.getVideoAnswer1ById(id);
    return responseFactory.successResponseFactory(reponse, "get video answer 1 by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidAnswer1(@RequestBody @Valid VideoAnswer1Request request) {
    VideoAnswer1Response reponse = vidAnswer1Service.createVideoAnswer1(request);
    return responseFactory.successResponseFactory(reponse, "create video answer success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidAnswer1(@PathVariable Long id, @RequestBody @Valid VideoAnswer1Request request) {
    VideoAnswer1Response reponse = vidAnswer1Service.updateVideoAnswer1(id, request);
    return responseFactory.successResponseFactory(reponse, "update video answer success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidAnswer1(@PathVariable Long id) {
    vidAnswer1Service.deleteVideoAnswer1(id);
    return responseFactory.successResponseFactory(null, "delete video answer success", 204);
  }

  @GetMapping("/video-question-situation-1/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByVideoQuestionSituation1Id(@PathVariable Long id) {
    List<VideoAnswer1Response> responses = vidAnswer1Service.getAllByVideoQuestionSituation1Id(id);
    return responseFactory.successResponseFactory(responses, "get all video answer 1s by video question situation 1 id success", 200);
  }
}
