package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_answer_2.VideoAnswer2Request;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VideoAnswer2Response;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoAnswer2.VidAnswer2Service;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-answers-2")
public class VidAnswer2Controller {
  private final VidAnswer2Service vidAnswer2Service;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVideoAnswer2ById(@PathVariable Long id) {
    VideoAnswer2Response response = vidAnswer2Service.getVideoAnswer2ById(id);
    return responseFactory.successResponseFactory(response, "get video answer 2 by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVideoAnswer2(@RequestBody @Valid VideoAnswer2Request request) {
    VideoAnswer2Response response = vidAnswer2Service.createVideoAnswer2(request);
    return responseFactory.successResponseFactory(response, "create video answer 2 success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVideoAnswer2(@PathVariable Long id, @RequestBody @Valid VideoAnswer2Request request) {
    VideoAnswer2Response response = vidAnswer2Service.updateVideoAnswer2(id, request);
    return responseFactory.successResponseFactory(response, "update video answer 2 success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVideoAnswer2(@PathVariable Long id) {
    vidAnswer2Service.deleteVideoAnswer2(id);
    return responseFactory.successResponseFactory(null, "delete video answer 2 success", 204);
  }
}
