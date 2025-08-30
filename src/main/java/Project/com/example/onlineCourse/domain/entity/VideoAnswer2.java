package Project.com.example.onlineCourse.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "video_answers_2")
public class VideoAnswer2 {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String answer;

  @JsonIgnore
  @OneToOne
  @JoinColumn(name = "video_question_id")
  VideoQuestion videoQuestion;
}
