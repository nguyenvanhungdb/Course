package Project.com.example.onlineCourse.domain.utils.mapper.helper.course_feecback;

import Project.com.example.onlineCourse.domain.entity.CourseFeedback;
import Project.com.example.onlineCourse.domain.entity.CourseRating;
import Project.com.example.onlineCourse.domain.repository.CourseFeedbackRepository;
import Project.com.example.onlineCourse.domain.repository.CourseRatingRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CourseFeedbackService implements ICourseFeedbackService {
  private final CourseFeedbackRepository courseFeedbackRepository;
  private final CourseRatingRepository courseRatingRepository;

  public void rateOrUpdateCourse(Long courseId, Long userId, int rating) {
    Optional<CourseFeedback> oldFeedbackOpt = courseFeedbackRepository.findByCourseIdAndUserId(courseId, userId);
    CourseRating courseRating = courseRatingRepository.findByCourseId(courseId)
            .orElseThrow(() -> new RuntimeException("CourseRating not found for courseId: " + courseId));

    if (courseRating.getCourse().getId() == null) {
      courseRating.getCourse().setId(courseId);
    }

    if (oldFeedbackOpt.isEmpty()) {
      CourseFeedback newFeedback = new CourseFeedback();
      newFeedback.getCourse().setId(courseId);
      newFeedback.getUser().setId(userId);
      newFeedback.setRating(rating);
      courseFeedbackRepository.save(newFeedback);

      courseRating.setTotalRating(courseRating.getTotalRating() + 1);
      increaseCounter(courseRating, rating);
    } else {
      CourseFeedback oldFeedback = oldFeedbackOpt.get();
      int oldRating = oldFeedback.getRating();
      if (oldRating != rating) {
        oldFeedback.setRating(rating);
        courseFeedbackRepository.save(oldFeedback);

        decreaseCounter(courseRating, oldRating);
        increaseCounter(courseRating, rating);
      }
    }

    int sum = courseRating.getTotalRating5() * 5 +
            courseRating.getTotalRating4() * 4 +
            courseRating.getTotalRating3() * 3 +
            courseRating.getTotalRating2() * 2 +
            courseRating.getTotalRating1() * 1;
    courseRating.setAverageRating((double) sum / courseRating.getTotalRating());
    courseRatingRepository.save(courseRating);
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

  public List<CourseFeedback> getFeedbacksByStar(Long courseId, int star) {
    return courseFeedbackRepository.findByCourseIdAndRating(courseId, star);
  }

}
