package Project.com.example.onlineCourse.domain.service.course_feedback;

import Project.com.example.onlineCourse.application.dto.request.course_feedback.CourseFeedbackRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseFeedbackResponse;

import java.util.List;

public interface ICourseFeedbackService {
  CourseFeedbackResponse rateOrUpdateCourse(CourseFeedbackRequest request);

  List<CourseFeedbackResponse> getFeedbacksByStar(Long courseId, int star);
}
