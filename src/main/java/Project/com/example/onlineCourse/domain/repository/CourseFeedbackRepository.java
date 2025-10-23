package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.CourseFeedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseFeedbackRepository extends JpaRepository<CourseFeedback, Long> {
  Optional<CourseFeedback> findByCourseIdAndUserId(Long courseId, Long userId);

  List<CourseFeedback> findAllByCourseIdAndRating(Long courseId, int star);
}
