package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.CourseRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRatingRepository extends JpaRepository<CourseRating, Long> {
  Optional<CourseRating> findByCourseId(Long courseId);
}
