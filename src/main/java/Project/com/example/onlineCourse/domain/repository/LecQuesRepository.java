package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.LectureQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface LecQuesRepository extends JpaRepository<LectureQuestion, Long> {
  List<LectureQuestion> findAllBySectionId(Long sectionId);

  Collection<Object> findAllBySectionCourseId(Long courseId);
}
