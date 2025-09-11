package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.lecture_slide.LecSlideRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.LecSlideResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.lecSlide.LecSlideService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/lecture-slides")
public class LecSlideController {
  private final LecSlideService lecSlideService;
  private final ResponseFactory responseFactory;

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getById(@PathVariable Long id) {
    LecSlideResponse lecVidResponse = lecSlideService.getLecSlideById(id);
    return responseFactory.successResponseFactory(lecVidResponse, "get lecture slide by id success", 200);
  }

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createLecSlide(@RequestBody @Valid LecSlideRequest request) {
    LecSlideResponse lecSlideResponse = lecSlideService.createLecSlide(request);
    return responseFactory.successResponseFactory(lecSlideResponse, "create lecture slide success", 201);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateLecSlide(@PathVariable Long id, @RequestBody @Valid LecSlideRequest request) {
    LecSlideResponse lecSlideResponse = lecSlideService.updateLecSlide(id, request);
    return responseFactory.successResponseFactory(lecSlideResponse, "update lecture slide success", 200);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteLecSlide(@PathVariable Long id) {
    lecSlideService.deleteLecSlide(id);
    return responseFactory.successResponseFactory(null, "delete lecture slide success", 204);
  }

  @GetMapping("/all")
  public ResponseEntity<ApiResponse<Object>> getAllLecSlides() {
    List<LecSlideResponse> lecSlideResponse = lecSlideService.getAllLecSlides();
    return responseFactory.successResponseFactory(lecSlideResponse, "get all lecture slides success", 200);
  }

  @GetMapping("/section/{sectionId}")
  public ResponseEntity<ApiResponse<Object>> getAllSlideBySectionId(@PathVariable Long sectionId) {
    List<LecSlideResponse> lecSlideResponse = lecSlideService.getAllLecSlidesBySectionId(sectionId);
    return responseFactory.successResponseFactory(lecSlideResponse, "get all lecture slides by section id success", 200);
  }

  @GetMapping("/course/{courseId}")
  public ResponseEntity<ApiResponse<Object>> getAllSlideByCourseId(@PathVariable Long courseId) {
    List<LecSlideResponse> lecSlideResponses = lecSlideService.getAllLecSlidesByCourseId(courseId);
    return responseFactory.successResponseFactory(lecSlideResponses, "get all lecture slides by course id success", 200);
  }
}
