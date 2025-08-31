package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoAnswerRepository extends JpaRepository<VideoAnswer, Long> {
  List<VideoAnswer> findAllByVideoQuestionSituationId(Long id);
}
