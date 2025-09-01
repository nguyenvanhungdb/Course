package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoAnswer1;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoAnswer1Repository extends JpaRepository<VideoAnswer1, Long> {
  List<VideoAnswer1> findAllByVideoQuestionSituation1Id(Long id);
}
