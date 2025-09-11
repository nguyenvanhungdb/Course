package Project.com.example.onlineCourse.domain.repository;

import Project.com.example.onlineCourse.domain.entity.VideoSegment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VidSegmentRepository extends JpaRepository<VideoSegment, Long> {
  List<VideoSegment> findAllByLectureVideoId(Long lectureVideoId);
}
