package Project.com.example.onlineCourse.infrastructure.controller;

import Project.com.example.onlineCourse.infrastructure.dto.LectureVideoEvent;
import Project.com.example.onlineCourse.infrastructure.service.LectureVideoProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${api.prefix}/lecture-videos")
@RequiredArgsConstructor
public class LectureVideoController {

  private final LectureVideoProducer producer;

  @PostMapping("/upload")
  public String uploadLectureVideo(@RequestBody LectureVideoEvent event) {
    producer.sendLectureVideoUploadedEvent(event);
    return "Lecture video upload event sent successfully";
  }
}
