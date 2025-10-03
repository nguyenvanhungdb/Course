package Project.com.example.onlineCourse.infrastructure.service;

import Project.com.example.onlineCourse.domain.entity.LectureVideo;
import Project.com.example.onlineCourse.domain.enums.VideoStatus;
import Project.com.example.onlineCourse.domain.exception.NotFoundException;
import Project.com.example.onlineCourse.domain.repository.LecVidRepository;
import Project.com.example.onlineCourse.infrastructure.dto.LectureVideoEvent;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class LectureVideoConsumer {

  private final LecVidRepository lecVidRepository;

  @Transactional
  @KafkaListener(topics = "lecture-video-uploaded", groupId = "lecture-video-group")
  public void handleLectureVideoUploaded(LectureVideoEvent event) {
    // Xử lý sự kiện video đã được tải lên
    System.out.println("Received lecture video uploaded event: " + event);
    // Thực hiện các hành động cần thiết, ví dụ: cập nhật trạng thái trong cơ sở dữ liệu

    log.info("handleLectureVideoUploaded: {}", event);

    LectureVideo lectureVideo = lecVidRepository.findById(event.getLectureVideoId())
            .orElseThrow(() -> new NotFoundException("Lecture video not found with id: " + event.getLectureVideoId()));
    lectureVideo.setStatus(VideoStatus.ENCODED);
    lecVidRepository.save(lectureVideo);

    log.info("Lecture video with id {} status updated to ENCODED", event.getLectureVideoId());
  }
}
