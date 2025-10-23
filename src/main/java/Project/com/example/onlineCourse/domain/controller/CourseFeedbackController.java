package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.course_feedback.CourseFeedbackRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.CourseFeedbackResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.course_feedback.CourseFeedbackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/course-feedbacks")
public class CourseFeedbackController {
  private final CourseFeedbackService courseFeedbackService;
  private final ResponseFactory responseFactory;

  @PostMapping("/rate")
  public ResponseEntity<ApiResponse<Object>> rateCourse(@Valid @RequestBody CourseFeedbackRequest request) {
    CourseFeedbackResponse response = courseFeedbackService.rateOrUpdateCourse(request);
    return responseFactory.successResponseFactory(response, "Rate course successfully", 200);
  }

  @GetMapping("/{courseId}/feedbacks/{star}")
  public ResponseEntity<ApiResponse<Object>> getFeedbacksByStar(@PathVariable Long courseId, @PathVariable int star) {
    List<CourseFeedbackResponse> responses = courseFeedbackService.getFeedbacksByStar(courseId, star);
    return responseFactory.successResponseFactory(responses, "Get feedbacks by star successfully", 200);
  }

}
