package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoVoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidVoiceRepository extends JpaRepository<VideoVoice, Long> {
  List<VideoVoice> findAllByLectureSlideId(Long lectureSlideId);

  List<VideoVoice> findAllByLectureVideoId(Long lectureVideoId);
}
