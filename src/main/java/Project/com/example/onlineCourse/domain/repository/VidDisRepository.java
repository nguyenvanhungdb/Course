package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoDiscover;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidDisRepository extends JpaRepository<VideoDiscover, Long> {
  List<VideoDiscover> findAllByLectureVideoId(Long lectureVideoId);

  List<VideoDiscover> findAllByLectureSlideId(Long lectureSlideId);
}
