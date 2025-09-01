package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoQuestionSituation1;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidQuesSituaRepository extends JpaRepository<VideoQuestionSituation1, Long> {
  List<VideoQuestionSituation1> findAllByLectureVideoId(Long lectureVideoId);

  List<VideoQuestionSituation1> findAllByLectureSlideId(Long lectureSlideId);
}
