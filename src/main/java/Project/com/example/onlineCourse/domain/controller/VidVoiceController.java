package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.video_voice.VidVoiceRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.VidVoiceResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.videoVoice.VidVoiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/video-voices")
public class VidVoiceController {
  private final VidVoiceService vidVoiceService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getVidVoiceById(@PathVariable Long id) {
    VidVoiceResponse response = vidVoiceService.getVidVoiceById(id);
    return responseFactory.successResponseFactory(response, "get video voice by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createVidVoice(@RequestBody @Valid VidVoiceRequest request) {
    VidVoiceResponse response = vidVoiceService.createVidVoice(request);
    return responseFactory.successResponseFactory(response, "create video voice success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVidVoice(@PathVariable Long id, @RequestBody @Valid VidVoiceRequest request) {
    VidVoiceResponse response = vidVoiceService.updateVidVoice(id, request);
    return responseFactory.successResponseFactory(response, "update video voice success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteVidVoice(@PathVariable Long id) {
    vidVoiceService.deleteVidVoice(id);
    return responseFactory.successResponseFactory(null, "delete video voice success", 200);
  }

  @GetMapping("/lecture-slide/{lectureSlideId}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureSlideId(@PathVariable Long lectureSlideId) {
    List<VidVoiceResponse> responses = vidVoiceService.getAllByLectureSlideId(lectureSlideId);
    return responseFactory.successResponseFactory(responses, "get all video voices by lecture slide id success", 200);
  }

  @GetMapping("/lecture-video/{lectureVideoId}")
  public ResponseEntity<ApiResponse<Object>> getAllByLectureVideoId(@PathVariable Long lectureVideoId) {
    List<VidVoiceResponse> responses = vidVoiceService.getAllByLectureVideoId(lectureVideoId);
    return responseFactory.successResponseFactory(responses, "get all video voices by lecture video id success", 200);
  }
}
