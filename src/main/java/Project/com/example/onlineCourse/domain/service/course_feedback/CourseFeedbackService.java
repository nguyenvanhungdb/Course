package Project.com.example.onlineCourse.domain.service.course_feedback;

import Project.com.example.onlineCourse.application.dto.request.course_feedback.CourseFeedbackRequest;
import Project.com.example.onlineCourse.application.dto.response.CourseFeedbackResponse;
import Project.com.example.onlineCourse.domain.entity.Course;
import Project.com.example.onlineCourse.domain.entity.CourseFeedback;
import Project.com.example.onlineCourse.domain.entity.CourseRating;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.CourseFeedbackRepository;
import Project.com.example.onlineCourse.domain.repository.CourseRatingRepository;
import Project.com.example.onlineCourse.domain.repository.CourseRepository;
import Project.com.example.onlineCourse.domain.repository.UserRepository;
import Project.com.example.onlineCourse.domain.utils.mapper.helper.course_feedback.CourseFeedbackMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CourseFeedbackService implements ICourseFeedbackService {
  private final CourseFeedbackMapper courseFeedbackMapper;
  private final CourseFeedbackRepository courseFeedbackRepository;
  private final CourseRepository courseRepository;
  private final UserRepository userRepository;
  private final CourseRatingRepository courseRatingRepository;

  @Override
  public CourseFeedbackResponse rateOrUpdateCourse(CourseFeedbackRequest request) {
    Course course = courseRepository.findById(request.getCourseId())
            .orElseThrow(() -> new RuntimeException("Course not found with id: " + request.getCourseId()));
    User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));
    Optional<CourseFeedback> oldFeedbackOpt = courseFeedbackRepository
            .findByCourseIdAndUserId(request.getCourseId(), request.getUserId());
    CourseRating courseRating = courseRatingRepository.findByCourseId(request.getCourseId())
            .orElseThrow(() -> new NotFoundException("CourseRating not found for courseId: " + request.getCourseId()));

    if (courseRating.getCourse().getId() == null) {
      courseRating.getCourse().setId(request.getCourseId());
    }

    if (oldFeedbackOpt.isEmpty()) {
      CourseFeedback newFeedback = new CourseFeedback();
      newFeedback.setCourse(course);
      newFeedback.setUser(user);
      newFeedback.setRating(request.getRating());
      courseFeedbackRepository.save(newFeedback);

      courseRating.setTotalRating(courseRating.getTotalRating() + 1);
      increaseCounter(courseRating, request.getRating());
    } else {
      CourseFeedback oldFeedback = oldFeedbackOpt.get();
      int oldRating = oldFeedback.getRating();
      if (oldRating != request.getRating()) {
        oldFeedback.setRating(request.getRating());
        courseFeedbackRepository.save(oldFeedback);

        decreaseCounter(courseRating, oldRating);
        increaseCounter(courseRating, request.getRating());
      }

    }

    int sum = courseRating.getTotalRating5() * 5 +
            courseRating.getTotalRating4() * 4 +
            courseRating.getTotalRating3() * 3 +
            courseRating.getTotalRating2() * 2 +
            courseRating.getTotalRating1() * 1;
    courseRating.setAverageRating((double) sum / courseRating.getTotalRating());
    courseRatingRepository.save(courseRating);
    CourseFeedback cf = oldFeedbackOpt.orElseThrow();
    return courseFeedbackMapper.toCourseFeedbackResponse(cf);

  }

  public void increaseCounter(CourseRating ratings, int rating) {
    switch (rating) {
      case 5 -> ratings.setTotalRating5(ratings.getTotalRating5() + 1);
      case 4 -> ratings.setTotalRating4(ratings.getTotalRating4() + 1);
      case 3 -> ratings.setTotalRating3(ratings.getTotalRating3() + 1);
      case 2 -> ratings.setTotalRating2(ratings.getTotalRating2() + 1);
      case 1 -> ratings.setTotalRating1(ratings.getTotalRating1() + 1);
    }
  }

  public void decreaseCounter(CourseRating ratings, int rating) {
    switch (rating) {
      case 5 -> ratings.setTotalRating5(ratings.getTotalRating5() - 1);
      case 4 -> ratings.setTotalRating4(ratings.getTotalRating4() - 1);
      case 3 -> ratings.setTotalRating3(ratings.getTotalRating3() - 1);
      case 2 -> ratings.setTotalRating2(ratings.getTotalRating2() - 1);
      case 1 -> ratings.setTotalRating1(ratings.getTotalRating1() - 1);
    }
  }

  @Override
  public List<CourseFeedbackResponse> getFeedbacksByStar(Long courseId, int star) {
    List<CourseFeedback> responses = courseFeedbackRepository.findAllByCourseIdAndRating(courseId, star);
    return courseFeedbackMapper.toCourseFeedbackResponses(responses);
  }

}
