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
@Table(name = "video_answers_1")
public class VideoAnswer1 {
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
     VideoQuestionSituation1 videoQuestionSituation1;

    @ManyToOne
    @JoinColumn(name = "video_question_id")
     VideoQuestion videoQuestion;
}
