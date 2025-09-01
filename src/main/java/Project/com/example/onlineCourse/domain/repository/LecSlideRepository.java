package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.LectureSlide;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LecSlideRepository extends JpaRepository<LectureSlide, Long> {
  List<LectureSlide> findAllBySectionId(Long sectionId);

  List<LectureSlide> findAllBySection_CourseId(Long courseId);
}
