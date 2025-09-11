package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoAnswerFast;
import Project.com.example.onlineCourse.domain.entity.VideoQuestionFast;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidAnsFastRepository extends JpaRepository<VideoAnswerFast, Long> {
  List<VideoAnswerFast> findByVideoQuestionFast(VideoQuestionFast video);
}
