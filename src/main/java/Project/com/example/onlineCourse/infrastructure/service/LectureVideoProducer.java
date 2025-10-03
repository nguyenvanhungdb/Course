package Project.com.example.onlineCourse.infrastructure.service;

import Project.com.example.onlineCourse.infrastructure.dto.LectureVideoEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LectureVideoProducer {

  private final KafkaTemplate<String, LectureVideoEvent> kafkaTemplate;
  private final String TOPIC = "lecture-video-uploaded";

  public void sendLectureVideoUploadedEvent(LectureVideoEvent event) {
    kafkaTemplate.send(TOPIC, event);
  }
}
