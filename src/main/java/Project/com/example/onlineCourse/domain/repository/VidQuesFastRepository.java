package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoQuestionFast;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidQuesFastRepository extends JpaRepository<VideoQuestionFast, Long> {
  List<VideoQuestionFast> findAllByLectureVideoId(Long lectureVideoId);

  List<VideoQuestionFast> findAllByLectureSlideId(Long lectureSlideId);
}
