package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_question_situation.VidQuesSituaRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VidQuesSituaResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoQuesSitua.VidQuesSituaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-questions-situations")
public class VidQuesSituaController {
  private final VidQuesSituaService vidQuesSituaService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidQuesSituaById(@PathVariable Long id) {
    VidQuesSituaResponse response = vidQuesSituaService.getVidQuesSituaById(id);
    return responseFactory.successResponseFactory(response, "get video question situation by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidQuesSitua(@RequestBody @Valid VidQuesSituaRequest request) {
    VidQuesSituaResponse response = vidQuesSituaService.createVidQuesSitua(request);
    return responseFactory.successResponseFactory(response, "create video question situation success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidQuesSitua(@PathVariable Long id, @RequestBody @Valid VidQuesSituaRequest request) {
    VidQuesSituaResponse response = vidQuesSituaService.updateVidQuesSitua(id, request);
    return responseFactory.successResponseFactory(response, "update video question situation success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidQuesSitua(@PathVariable Long id) {
    vidQuesSituaService.deleteVidQuesSitua(id);
    return responseFactory.successResponseFactory(null, "delete video question situation success", 204);
  }

  @GetMapping("/lecture-video/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureVideoId(@PathVariable Long id) {
    List<VidQuesSituaResponse> response = vidQuesSituaService.getAllByLectureVideoId(id);
    return responseFactory.successResponseFactory(response, "get all video question situations by lecture video id success", 200);
  }

  @GetMapping("/lecture-slide/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureSlideId(@PathVariable Long id) {
    List<VidQuesSituaResponse> response = vidQuesSituaService.getAllByLectureSlideId(id);
    return responseFactory.successResponseFactory(response, "get all video question situations by lecture slide id success", 200);
  }

}
