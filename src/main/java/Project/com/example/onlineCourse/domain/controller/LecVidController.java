package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.lecture_video.LecVidRequest;
import Project.com.example.onlineCourse.application.dto.request.lecture_video.VideoRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.LecVidResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.lecVideo.LecVidService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/lectures-videos")
public class LecVidController {
  private final LecVidService lecVidService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createLecVid(@RequestBody @Valid LecVidRequest request) {
    LecVidResponse lecVidResponse = lecVidService.create(request);
    return responseFactory.successResponseFactory(lecVidResponse, "create lecture video success", 201);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteLecVid(@PathVariable Long id) {
    lecVidService.deleteById(id);
    return responseFactory.successResponseFactory(null, "delete lecture video success", 204);
  }

  @PostMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateLecVid(@RequestBody @Valid LecVidRequest request, @PathVariable Long id) {
    LecVidResponse lecVidResponse = lecVidService.updateById(id, request);
    return responseFactory.successResponseFactory(lecVidResponse, "update lecture video success", 200);
  }

  @GetMapping("{id}")
  public ResponseEntity<ApiResponse<Object>> getLecVidById(@PathVariable Long id) {
    LecVidResponse lecVidResponse = lecVidService.getByLecVidId(id);
    return responseFactory.successResponseFactory(lecVidResponse, "get lecture video by id success", HttpStatus.OK.value());
  }

  @GetMapping("/section/{id}")
  public ResponseEntity<ApiResponse<Object>> getAllBySectionId(@PathVariable Long id) {
    List<LecVidResponse> lecVidResponses = lecVidService.getAllLecVidsBySectionId(id);
    return responseFactory.successResponseFactory(lecVidResponses, "get all lecture videos by section id success", HttpStatus.OK.value());
  }

  @PostMapping("/url/{id}")
  public ResponseEntity<ApiResponse<Object>> updateVideoUrl(@PathVariable Long id, @RequestBody @Valid VideoRequest videoRequest) {
    LecVidResponse lecVidResponse = lecVidService.updateVideoUrl(id, videoRequest);
    return responseFactory.successResponseFactory(lecVidResponse, "update lecture video url success", HttpStatus.OK.value());
  }

  @GetMapping("/course/{courseId}")
  public ResponseEntity<ApiResponse<Object>> getAllLecVidsByCourseId(@PathVariable Long courseId) {
    List<LecVidResponse> lecVidResponses = lecVidService.getAllLecVidsByCourseId(courseId);
    return responseFactory.successResponseFactory(lecVidResponses, "get all lecture videos by course id success", HttpStatus.OK.value());
  }

}
