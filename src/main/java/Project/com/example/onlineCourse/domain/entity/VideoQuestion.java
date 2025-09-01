package Project.com.example.onlineCourse.domain.entity;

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
@Table(name = "video_questions")
public class VideoQuestion {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  String question;
  String answer;

  @ManyToOne
  @JoinColumn(name = "vidQuesSitua_id")
  VideoQuestionSituation videoQuestionSituation;

//  @OneToMany(mappedBy = "videoQuestion", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//  List<VideoAnswer> videoAnswers;
}

