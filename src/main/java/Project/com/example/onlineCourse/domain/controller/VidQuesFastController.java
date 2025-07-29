package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_question_fast.VidQuesFastRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VidQuesFastResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoQuesFast.VidQuesFastService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-questions-fast")
public class VidQuesFastController {
  private final VidQuesFastService vidQuesFastService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidQuesFastById(@PathVariable Long id) {
    VidQuesFastResponse response = vidQuesFastService.getVidQuesFastById(id);
    return responseFactory.successResponseFactory(response, "get video question fast by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidQuesFast(@RequestBody @Valid VidQuesFastRequest request) {
    VidQuesFastResponse response = vidQuesFastService.createVidQuesFast(request);
    return responseFactory.successResponseFactory(response, "create video question fast success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidQuesFast(@PathVariable Long id, @RequestBody @Valid VidQuesFastRequest request) {
    VidQuesFastResponse response = vidQuesFastService.updateVidQuesFast(id, request);
    return responseFactory.successResponseFactory(response, "update video question fast success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidQuesFast(@PathVariable Long id) {
    vidQuesFastService.deleteVidQuesFast(id);
    return responseFactory.successResponseFactory(null, "delete video question fast success", 204);
  }

  @GetMapping("/lecture-video/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureVideoId(@PathVariable Long id) {
    List<VidQuesFastResponse> response = vidQuesFastService.getAllByLectureVideoId(id);
    return responseFactory.successResponseFactory(response, "get all video question fasts by lecture video id success", 200);
  }

  @GetMapping("/lecture-slide/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureSlideId(@PathVariable Long id) {
    List<VidQuesFastResponse> response = vidQuesFastService.getAllByLectureSlideId(id);
    return responseFactory.successResponseFactory(response, "get all video question fasts by lecture slide id success", 200);
  }
}
