package Project.com.example.onlineCourse.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Table(name = "video_answers")
public class VideoAnswer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String question;
  String description;
  String answer_1;
  String answer_2;
  int corAnswer;

  @ManyToOne
  @JoinColumn(name = "vid_ques_id")
  VideoQuestionSituation videoQuestionSituation;

//  @ManyToOne
//  @JoinColumn(name = "video_question_id")
//  VideoQuestion videoQuestion;
}
