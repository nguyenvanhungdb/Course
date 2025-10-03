package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course_feecback.CourseFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/course-feedbacks")
public class CourseFeedbackController {
  private final CourseFeedbackService courseFeedbackService;
  private final ResponseFactory responseFactory;

  @PostMapping("/{courseId}/rate")
  public ResponseEntity<ApiResponse<Object>> rateCourse(
          @PathVariable Long courseId, @RequestParam Long userId, @RequestParam int rating) {
    courseFeedbackService.rateOrUpdateCourse(courseId, userId, rating);
    return responseFactory.successResponseFactory(null, "Rate course successfully", 200);
  }

  @GetMapping("/{courseId}/feedbacks/{star}")
  public ResponseEntity<ApiResponse<Object>> getFeedbacksByStar(@PathVariable Long courseId, @PathVariable int star) {
    return responseFactory.successResponseFactory(courseFeedbackService.getFeedbacksByStar(courseId, star), "Get feedbacks by star successfully", 200);
  }

}
