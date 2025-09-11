package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoQuestionSituation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidQuesSituaRepository extends JpaRepository<VideoQuestionSituation, Long> {
  List<VideoQuestionSituation> findAllByLectureVideoId(Long lectureVideoId);

  List<VideoQuestionSituation> findAllByLectureSlideId(Long lectureSlideId);
}
