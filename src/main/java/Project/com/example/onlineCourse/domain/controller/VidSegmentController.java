package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_segment.VidSegmentRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VidSegmentResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoSegment.VidSegmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-segments")
public class VidSegmentController {
  private final VidSegmentService vidSegmentService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidSegmentById(@PathVariable Long id) {
    VidSegmentResponse vidSegmentResponse = vidSegmentService.getVidSegmentById(id);
    return responseFactory.successResponseFactory(vidSegmentResponse, "get video segment by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidSegment(@RequestBody @Valid VidSegmentRequest request) {
    VidSegmentResponse vidSegmentResponse = vidSegmentService.createVidSegment(request);
    return responseFactory.successResponseFactory(vidSegmentResponse, "create video segment success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidSegment(@PathVariable Long id, @RequestBody @Valid VidSegmentRequest request) {
    VidSegmentResponse vidSegmentResponse = vidSegmentService.updateVidSegment(id, request);
    return responseFactory.successResponseFactory(vidSegmentResponse, "update video segment success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidSegment(@PathVariable Long id) {
    vidSegmentService.deleteVidSegment(id);
    return responseFactory.successResponseFactory(null, "delete video segment success", 204);
  }

  @GetMapping("/lecture-video/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllVidSegmentsByLectureVideoId(@PathVariable Long id) {
    List<VidSegmentResponse> vidSegmentResponses = vidSegmentService.getAllVidSegmentsByLectureVideoId(id);
    return responseFactory.successResponseFactory(vidSegmentResponses, "get all video segments by lecture video id success", 200);
  }

}
