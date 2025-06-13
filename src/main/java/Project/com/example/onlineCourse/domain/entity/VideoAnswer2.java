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
@Table(name = "video_answers_2")
public class VideoAnswer2 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String answer;

    @OneToOne
    @JoinColumn(name = "video_question_id")
     VideoQuestion videoQuestion;
}
