package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_discover.VidDisRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VidDisResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoDiscover.VidDiscoverService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-discover")
public class VidDiscoverController {
  private final VidDiscoverService vidDiscoverService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidDisById(@PathVariable Long id) {
    VidDisResponse response = vidDiscoverService.getVidDisById(id);
    return responseFactory.successResponseFactory(response, "get video discover by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidDis(@RequestBody @Valid VidDisRequest request) {
    VidDisResponse response = vidDiscoverService.createVidDis(request);
    return responseFactory.successResponseFactory(response, "create video discover success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidDis(@PathVariable Long id, @RequestBody @Valid VidDisRequest request) {
    VidDisResponse response = vidDiscoverService.updateVidDis(id, request);
    return responseFactory.successResponseFactory(response, "update video discover success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidDis(@PathVariable Long id) {
    vidDiscoverService.deleteVidDis(id);
    return responseFactory.successResponseFactory(null, "delete video discover success", 204);
  }

  @GetMapping("/lecture-video/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureVideoId(@PathVariable Long id) {
    List<VidDisResponse> response = vidDiscoverService.getAllByLectureVideoId(id);
    return responseFactory.successResponseFactory(response, "get all video discover by lecture video id success", 200);
  }

  @GetMapping("/lecture-slide/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureSlideId(@PathVariable Long id) {
    List<VidDisResponse> response = vidDiscoverService.getAllByLectureSlideId(id);
    return responseFactory.successResponseFactory(response, "get all video discover by lecture slide id success", 200);
  }

}
