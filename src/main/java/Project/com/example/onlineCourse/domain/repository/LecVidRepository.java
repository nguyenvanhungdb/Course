package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.LectureVideo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LecVidRepository extends JpaRepository<LectureVideo, Long> {
  List<LectureVideo> findAllBySectionId(Long sectionId);

  List<LectureVideo> findAllBySection_CourseId(Long courseId);
}
