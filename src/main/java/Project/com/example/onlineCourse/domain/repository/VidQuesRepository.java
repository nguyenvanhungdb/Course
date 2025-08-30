package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidQuesRepository extends JpaRepository<VideoQuestion, Long> {
  List<VideoQuestion> findAllByVideoQuestionSituation1Id(Long situationId);

  List<VideoQuestion> findAllByVideoAnswer2Id(Long id);
}
