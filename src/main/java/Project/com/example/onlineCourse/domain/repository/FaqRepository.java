package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.CourseFaq;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FaqRepository extends JpaRepository<CourseFaq, Long> {
  List<CourseFaq> findCourseFaqByCourseId(Long courseId);
}
