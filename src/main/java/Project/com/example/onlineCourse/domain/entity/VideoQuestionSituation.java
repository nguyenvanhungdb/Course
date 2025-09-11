package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Table(name = "video_question_situations")
public class VideoQuestionSituation {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String title;
  String description;
  String colorThumbnail;
  int timeAppear;

  @ManyToOne
  @JoinColumn(name = "lecture_video_question_id")
  LectureVideo lectureVideo;

  @OneToMany(mappedBy = "videoQuestionSituation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoAnswer> videoAnswers;

  @OneToMany(mappedBy = "videoQuestionSituation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  List<VideoQuestion> videoQuestions;

  @ManyToOne
  @JoinColumn(name = "lecture_slide_question_id")
  LectureSlide lectureSlide;
}
