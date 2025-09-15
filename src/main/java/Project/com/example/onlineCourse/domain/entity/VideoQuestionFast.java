package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "video_question_fasts")
public class VideoQuestionFast {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String question;

  String image;
  String fileName;
  String fileType;
  String downloadUrl;

  //   String status;

  String resCorrect;
  String resFalse;
  int skipTime;
  int timeAppear;

  @OneToMany(mappedBy = "videoQuestionFast", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoAnswerFast> videoAnswerFast;

  @ManyToOne
  @JoinColumn(name = "lecture_video_id")
  LectureVideo lectureVideo;

  @ManyToOne
  @JoinColumn(name = "lecture_slide_id")
  LectureSlide lectureSlide;
}
